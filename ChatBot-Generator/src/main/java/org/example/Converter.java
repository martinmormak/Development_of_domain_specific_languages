package org.example;

import org.main.Response;
import org.main.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Converter {

    private Scanner myReader;
    private final Pattern patternToDivideResponseFromTriggerSequence;
    private final Pattern patternToGetNesting;

    public Converter() {
        try {
            File myObj = new File("./templates/domain_specific_language.txt");
            myReader = new Scanner(myObj);
        }catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        patternToDivideResponseFromTriggerSequence = Pattern.compile(" -> ", Pattern.CASE_INSENSITIVE);
        patternToGetNesting = Pattern.compile("-", Pattern.CASE_INSENSITIVE);
    }

    public List<Trigger> convertFileToChatBot(){
        Stack<Trigger> triggerStack = new Stack<>();
        List<Trigger> triggerList = new ArrayList<>();
        while (myReader.hasNextLine()) {
            String line = myReader.nextLine();
            System.out.println(line);
            Matcher matcherToDivideResponseFromTriggerSequence = patternToDivideResponseFromTriggerSequence.matcher(line);
            if(matcherToDivideResponseFromTriggerSequence.find()) {
                String triggerSequence = line.substring(0, matcherToDivideResponseFromTriggerSequence.start());
                String responseText = line.substring(matcherToDivideResponseFromTriggerSequence.end());

                Matcher matcherToGetNesting = patternToGetNesting.matcher(triggerSequence);

                int actualLevel = 0;
                String newTriggerSequence = triggerSequence;

                while(matcherToGetNesting.find()) {
                    actualLevel++;
                    newTriggerSequence = triggerSequence.substring(matcherToGetNesting.end()+1);
                }

                triggerSequence = newTriggerSequence;

                System.out.println("Trigger sequence " + triggerSequence + ", ResponseText " + responseText + ", Level " + actualLevel);

                Trigger newTrigger  = new Trigger(new Response(responseText,"print"),triggerSequence);

                Trigger oldTrigger = null;

                while (triggerStack.size()>=actualLevel && !triggerStack.isEmpty()) {
                    oldTrigger = triggerStack.pop();
                }

                if(actualLevel==0){
                    triggerList.add(newTrigger);
                }else {
                    oldTrigger.addTrigger(newTrigger);
                    triggerStack.push(oldTrigger);
                }
                triggerStack.push(newTrigger);

            }
        }
        return triggerList;
    }
}
