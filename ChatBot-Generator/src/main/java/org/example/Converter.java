package org.example;

import org.main.Response;
import org.main.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Converter {

    public static List<Trigger> convertFileToChatBot(String pathname){

        Pattern divideTriggerResponsePattern = Pattern.compile("->");
        Pattern nestingPattern = Pattern.compile("-");

        Scanner fileReader = getReader(pathname);
        if(fileReader == null) return new ArrayList<>();

        Stack<Trigger> triggerStack = new Stack<>();
        List<Trigger> triggerList = new ArrayList<>();

        while (fileReader.hasNextLine()) {

            String line = fileReader.nextLine();

            Matcher divideTriggerResponseMatcher = divideTriggerResponsePattern.matcher(line);

            if(noSequenceFound(divideTriggerResponseMatcher)) continue;

            String triggerSequence = getTriggerSequence(line, divideTriggerResponseMatcher);
            String responseText = getResponseText(line, divideTriggerResponseMatcher);

            Matcher nestingMatcher = nestingPattern.matcher(triggerSequence);

            int nestingLevel = 0;
            while(nestingMatcher.find()) {
                nestingLevel++;
                triggerSequence = triggerSequence.substring(nestingMatcher.end() + 1);
            }

            Trigger newTrigger  = new Trigger(new Response(responseText,"print"),triggerSequence);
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

    private static String getTriggerSequence(String line, Matcher matcherToDivideResponseFromTriggerSequence) {
        return line.substring(0, matcherToDivideResponseFromTriggerSequence.start())
                .stripLeading()
                .stripTrailing();
    }
}
