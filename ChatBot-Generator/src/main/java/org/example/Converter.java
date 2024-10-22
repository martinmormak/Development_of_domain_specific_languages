package org.example;

import org.exceptions.ConverterException;
import org.main.ActionType;
import org.main.Response;
import org.main.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Converter {

    public static List<Trigger> convertFileToChatBot(String pathname) {

        Pattern divideTriggerResponsePattern = Pattern.compile("->");

        Scanner fileReader = getReader(pathname);
        if(fileReader == null) return new ArrayList<>();

        Stack<Trigger> triggerStack = new Stack<>();
        List<Trigger> triggerList = new ArrayList<>();

        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();
            if(line.isEmpty()) continue;

            Matcher divideTriggerResponseMatcher = divideTriggerResponsePattern.matcher(line);

            if(isQuitLine(line)) {
                String subLine = line.substring(line.indexOf("<") + 1, line.indexOf(">"))
                        .stripLeading()
                        .stripTrailing();
                triggerList.add(lineHaveMultipleTriggers(subLine) ? new Trigger(new Response(ActionType.QUIT,""), getListOfTriggers(subLine)) : new Trigger(new Response(ActionType.QUIT,""),subLine));
            }
            else if(noSequenceFound(divideTriggerResponseMatcher) && !isQuitLine(line))throw new ConverterException("Cannot process line: " + line);

            String triggerSequence = getTriggersSequence(line, divideTriggerResponseMatcher);
            String responseText = getResponseText(line, divideTriggerResponseMatcher);

            validateTriggerAndResponse(triggerSequence, responseText);

            int nestingLevel = getNestingLevel(triggerSequence);
            triggerSequence = getTrigger(triggerSequence, nestingLevel);

            Trigger newTrigger;

            newTrigger = lineHaveMultipleTriggers(triggerSequence) ? new Trigger(new Response(responseText, "print"), getListOfTriggers(triggerSequence)) : new Trigger(new Response(responseText,"print"),triggerSequence);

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

    private static boolean isQuitLine(String line) {
        return line.contains("<") && line.contains(">");
    }

    private static void validateTriggerAndResponse(String triggerSequence, String responseText) {
        if(triggerSequence.isEmpty()) throw new ConverterException("Response: \"" + responseText + "\" doesn't have assigned trigger");
        else if(responseText.isEmpty()) throw new ConverterException("Trigger: \"" + triggerSequence + "\" doesn't have assigned response");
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
            System.out.println("No file found.");
            return null;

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

    private static Boolean lineHaveMultipleTriggers(String triggerSequence) {
        return triggerSequence.contains("|");
    }

    private static List<String> getListOfTriggers(String triggerSequence) {
        List<String> listOfTriggers = new ArrayList<>();

        // Use a delimiter, here it's a pipe (|), change as needed
        Pattern divideTriggersPattern = Pattern.compile("\\|");

        Matcher divideTriggersMatcher = divideTriggersPattern.matcher(triggerSequence);

        if (noSequenceFound(divideTriggersMatcher)) return null;

        // While there are matches, add to the list
        do {
            listOfTriggers.add(triggerSequence.substring(0, divideTriggersMatcher.start())
                    .stripLeading()
                    .stripTrailing());
            triggerSequence = triggerSequence.substring(divideTriggersMatcher.end())
                    .stripLeading()
                    .stripTrailing();
            divideTriggersMatcher = divideTriggersPattern.matcher(triggerSequence);
        } while (divideTriggersMatcher.find());

        listOfTriggers.add(triggerSequence
                .stripLeading()
                .stripTrailing());

        return listOfTriggers;
    }
}
