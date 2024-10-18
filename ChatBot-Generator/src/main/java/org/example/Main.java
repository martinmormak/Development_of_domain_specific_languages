package org.example;

import org.main.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        /*try {
            File myObj = new File("./templates/domain_specific_language.txt");
            Scanner myReader = new Scanner(myObj);
            Pattern patternToDivideResponseFromTriggerSequence = Pattern.compile(" -> ", Pattern.CASE_INSENSITIVE);
            Pattern patternToGetNesting = Pattern.compile("-", Pattern.CASE_INSENSITIVE);
            int count = 0;
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                System.out.println(line);
                Matcher matcherToDivideResponseFromTriggerSequence = patternToDivideResponseFromTriggerSequence.matcher(line);
                int level = 0;
                if(matcherToDivideResponseFromTriggerSequence.find()) {
                    count++;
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

                    //Trigger newTrigger  = new Trigger(new Response("Say what?","print"),"say");
                    //trigger.addTrigger(newTrigger));
                }
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }*/
        Converter converter = new Converter();
        List<Trigger> triggers = converter.convertFileToChatBot();
        System.out.println(triggers);
    }
}