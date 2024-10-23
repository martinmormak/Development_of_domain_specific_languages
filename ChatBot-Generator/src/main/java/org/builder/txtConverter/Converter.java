package org.builder.txtConverter;

import org.exceptions.ConverterException;
import org.core.ActionType;
import org.core.Response;
import org.core.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Converter {

    public static List<Trigger> convertFileToChatBot(String pathname){

        Pattern divideTriggerResponsePattern = Pattern.compile("->");

        Scanner fileReader = getReader(pathname);

        Stack<Trigger> triggerStack = new Stack<>();
        List<Trigger> triggerList = new ArrayList<>();

        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();
            if(line.isEmpty()) continue;

            Matcher divideTriggerResponseMatcher = divideTriggerResponsePattern.matcher(line);

            if(noSequenceFound(divideTriggerResponseMatcher) && ! isQuitDefineLine(line)) throw new ConverterException("Cannot process line: " + line);
            else if (isQuitDefineLine(line)) {
                defineQuitTrigger(line, triggerList);
                continue;
            }

            String triggerSequence = getTriggersSequence(line, divideTriggerResponseMatcher);
            String responseText = getResponseText(line, divideTriggerResponseMatcher);

            validateTriggerAndResponse(triggerSequence, responseText);

            int nestingLevel = getNestingLevel(triggerSequence);
            triggerSequence = getTrigger(triggerSequence, nestingLevel);

            Trigger newTrigger = getTriggerFromLine(triggerSequence, responseText, ActionType.PRINT);
            Trigger parentTrigger = null;

            // Remove triggers that are deeper nested than newTrigger
            while (triggerStack.size() >= nestingLevel && !triggerStack.isEmpty()) parentTrigger = triggerStack.pop();

            if(nestingLevel == 0) triggerList.add(newTrigger);
            else if( parentTrigger != null ) {
                parentTrigger.addTrigger(newTrigger);
                triggerStack.push(parentTrigger);
            }

            triggerStack.push(newTrigger);
        }

        return triggerList;
    }

    private static Trigger getTriggerFromLine(String triggerSequence, String responseText, ActionType actionType) {
        if(hasMultipleTriggers(triggerSequence)) return new Trigger(new Response(responseText, actionType), getListOfTriggers(triggerSequence)) ;

        return new Trigger(new Response(responseText, actionType), triggerSequence);
    }

    private static void defineQuitTrigger(String line, List<Trigger> triggerList) {
        String subLine = line.substring(line.indexOf("<") + 1, line.indexOf(">"));

        triggerList.add(getTriggerFromLine(subLine, "", ActionType.QUIT));
    }

    private static boolean isQuitDefineLine(String line) {
        return line.contains("<") && line.contains(">") && !line.contains("->");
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
}
