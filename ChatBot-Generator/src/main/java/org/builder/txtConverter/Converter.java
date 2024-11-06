package org.builder.txtConverter;

import org.core.DialogChatbot;
import org.exceptions.ConverterException;
import org.core.ActionType;
import org.core.Response;
import org.core.TriggerResponseMapper;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Converter {
    private static String name;
    private static String welcomeMessage;
    private static String goodbyeMessage;
    private static String noResponseMessage;

    public static DialogChatbot convertFileToChatBot(String pathname){
        Pattern divideTriggerResponsePattern = Pattern.compile("->");

        Scanner fileReader = getReader(pathname);

        Stack<TriggerResponseMapper> triggerResponseMapperStack = new Stack<>();
        List<TriggerResponseMapper> triggerResponseMapperList = new ArrayList<>();

        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();
            if(line.isEmpty()) continue;

            Matcher divideTriggerResponseMatcher = divideTriggerResponsePattern.matcher(line);

            if (isQuitDefineLine(line, triggerResponseMapperList)) continue;
            else if (isChatbotParameterLine(line)) continue;

            if(noSequenceFound(divideTriggerResponseMatcher)) throw new ConverterException("Cannot process line: " + line);

            String triggerSequence = getTriggersSequence(line, divideTriggerResponseMatcher);
            String responseText = getResponseText(line, divideTriggerResponseMatcher);

            validateTriggerAndResponse(triggerSequence, responseText);

            int nestingLevel = getNestingLevel(triggerSequence);
            triggerSequence = getTrigger(triggerSequence, nestingLevel);

            TriggerResponseMapper newTriggerResponseMapper = getTriggerFromLine(triggerSequence, responseText, ActionType.RESPOND);
            TriggerResponseMapper parentTriggerResponseMapper = null;

            // Remove triggers that are deeper nested than newTrigger
            while (triggerResponseMapperStack.size() >= nestingLevel && !triggerResponseMapperStack.isEmpty()) parentTriggerResponseMapper = triggerResponseMapperStack.pop();

            if(nestingLevel == 0) triggerResponseMapperList.add(newTriggerResponseMapper);
            else if( parentTriggerResponseMapper != null ) {
                parentTriggerResponseMapper.addMapper(newTriggerResponseMapper);
                triggerResponseMapperStack.push(parentTriggerResponseMapper);
            }

            triggerResponseMapperStack.push(newTriggerResponseMapper);
        }

        if(name == null) throw new ConverterException("No chatbot name defined");

        DialogChatbot dialogChatbot = new DialogChatbot(name, welcomeMessage, goodbyeMessage, noResponseMessage);
        dialogChatbot.addTrigger(triggerResponseMapperList);

        return dialogChatbot;
    }


    private static TriggerResponseMapper getTriggerFromLine(String triggerSequence, String responseText, ActionType actionType) {
        if(hasMultipleTriggers(triggerSequence)) return new TriggerResponseMapper(new Response(responseText, actionType), getListOfTriggers(triggerSequence)) ;

        return new TriggerResponseMapper(new Response(responseText, actionType), triggerSequence);
    }

    private static void defineQuitTrigger(String line, List<TriggerResponseMapper> triggerResponseMapperList) {
        String subLine = line.substring(line.indexOf("<") + 1, line.indexOf(">"));

        triggerResponseMapperList.add(getTriggerFromLine(subLine, "", ActionType.QUIT));
    }

    private static boolean isQuitDefineLine(String line, List<TriggerResponseMapper> triggerResponseMapperList) {
        if( !line.contains("<") || !line.contains(">") || line.contains("->")) return false;

        defineQuitTrigger(line, triggerResponseMapperList);

        return true;
    }

    private static void validateTriggerAndResponse(String triggerSequence, String responseText) {
        if(triggerSequence.isEmpty()) throw new ConverterException("No trigger for response: " + responseText);
        if(responseText.isEmpty()) throw new ConverterException("No response for trigger: " + triggerSequence);
    }

    private static String getTrigger(String triggerSequence, int nestingLevel) {
        if(nestingLevel > 0) triggerSequence = triggerSequence.replace('-',' ');

        return triggerSequence.stripLeading();
    }

    private static int getNestingLevel(String triggerSequence) {
        Pattern nestingPattern = Pattern.compile("-");
        Matcher nestingMatcher = nestingPattern.matcher(triggerSequence);

        return (int) nestingMatcher.results().count();
    }

    private static boolean noSequenceFound(Matcher matcherToDivideResponseFromTriggerSequence) {
        return !matcherToDivideResponseFromTriggerSequence.find();
    }

    private static Scanner getReader(String pathname) {

        try {
            File inputFile = new File(pathname);
            return new Scanner(inputFile);

        }catch (FileNotFoundException e) {
            throw new ConverterException("No file to convert found", e);
        }
    }

    private static String getResponseText(String line, Matcher matcherToDivideResponseFromTriggerSequence) {
        return line.substring(matcherToDivideResponseFromTriggerSequence.end())
                .stripLeading()
                .stripTrailing();
    }

    private static String getTriggersSequence(String line, Matcher matcherToDivideResponseFromTriggerSequence) {
        return line.substring(0, matcherToDivideResponseFromTriggerSequence.start())
                .stripLeading()
                .stripTrailing();
    }

    private static Boolean hasMultipleTriggers(String triggerSequence) {
        return triggerSequence.contains("|");
    }

    private static List<String> getListOfTriggers(String triggerSequence) {
        List<String> listOfTriggers = new ArrayList<>();

        Pattern divideTriggersPattern = Pattern.compile("\\|");
        String[] triggers = divideTriggersPattern.split(triggerSequence);

        for (String trigger: triggers) listOfTriggers.add(trigger.stripLeading().stripTrailing());

        return listOfTriggers;
    }


    private static boolean isChatbotParameterLine(String line) {
        if(line.contains("->")) return false;


        Pattern namePattern = Pattern.compile("Name\\s*=", Pattern.CASE_INSENSITIVE);
        Matcher nameMatcher = namePattern.matcher(line);
        if (nameMatcher.find()) return setName(getResponseText(line, nameMatcher));

        Pattern welcomePattern = Pattern.compile("WelcomeMessage\\s*=", Pattern.CASE_INSENSITIVE);
        Matcher welcomeMatcher = welcomePattern.matcher(line);
        if (welcomeMatcher.find()) return setWelcomeMessage(getResponseText(line, welcomeMatcher));

        Pattern goodbyePattern = Pattern.compile("GoodbyeMessage\\s*=", Pattern.CASE_INSENSITIVE);
        Matcher goodbyeMatcher = goodbyePattern.matcher(line);
        if (goodbyeMatcher.find()) return setGoodbyeMessage(getResponseText(line, goodbyeMatcher));

        Pattern noResponsePattern = Pattern.compile("NoResponseMessage\\s*=", Pattern.CASE_INSENSITIVE);
        Matcher noResponseMatcher = noResponsePattern.matcher(line);
        if (noResponseMatcher.find()) return setNoResponseMessage(getResponseText(line, noResponseMatcher));

        return false;
    }

    private static boolean setName(String name) {
        if(name == null) throw new ConverterException("Chatbot name already defined");

        Converter.name = name;
        return true;
    }

    private static boolean setNoResponseMessage(String noResponseMessage) {
        if(noResponseMessage == null) throw new ConverterException("No response message already defined");

        Converter.noResponseMessage = noResponseMessage;
        return true;
    }

    private static boolean setGoodbyeMessage(String goodbyeMessage) {
        if(goodbyeMessage == null) throw new ConverterException("Goodbye message already defined");

        Converter.goodbyeMessage = goodbyeMessage;
        return true;
    }

    private static boolean setWelcomeMessage(String welcomeMessage) {
        if(welcomeMessage == null) throw new ConverterException("Welcome message already defined");

        Converter.welcomeMessage = welcomeMessage;
        return true;
    }


}
