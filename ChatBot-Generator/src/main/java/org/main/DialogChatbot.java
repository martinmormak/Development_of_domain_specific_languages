package org.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DialogChatbot {

    /*
    * TODO:
    *  1. Define more polished way of defining a way to quit chatbot
    *  2. After Implementing multiple triggers having the same response update getTrigger function to accommodate this new functionality.
    * */

    private String welcomeMessage;
    private String goodbyeMessage;
    private final String chatBotName;
    private String noResponseMessage;
    private final List<Trigger> triggers = new ArrayList<>();


    public DialogChatbot(String chatBotName, String welcomeMessage, String goodbyeMessage, String noResponseMessage) {
        this.chatBotName = chatBotName;
        this.welcomeMessage = welcomeMessage;
        this.goodbyeMessage = goodbyeMessage;
        this.noResponseMessage = noResponseMessage;
    }

    public DialogChatbot (String chatBotName, String welcomeMessage, String goodbyeMessage) {
        this.chatBotName = chatBotName;
        this.welcomeMessage = welcomeMessage;
        this.goodbyeMessage = goodbyeMessage;
    }
    public DialogChatbot (String chatBotName, String welcomeMessage) {
        this.chatBotName = chatBotName;
        this.welcomeMessage = welcomeMessage;
    }
    public DialogChatbot (String chatBotName) {
        this.chatBotName = chatBotName;
    }


    private void printWelcomeMessage() {
        if(welcomeMessage != null && !welcomeMessage.isEmpty())System.out.println(welcomeMessage);
        else System.out.println("Welcome to " + chatBotName + "!");
    }

    private void printGoodbyeMessage() {
        if(goodbyeMessage != null && !goodbyeMessage.isEmpty())System.out.println(goodbyeMessage);
        else System.out.println("Goodbye! Thanks for using " + chatBotName + "!");
    }

    private void printNoResponseMessage() {
        if(noResponseMessage != null && !noResponseMessage.isEmpty())System.out.println(noResponseMessage);
        else System.out.println("At this time cannot provide an answer to this specific prompt!");
    }

    public void activateChatbot(){

        this.printWelcomeMessage();

        Trigger activeTrigger;
        Scanner input = new Scanner(System.in);
        String userInput;

        do {
            System.out.print("# ");
            userInput = input.nextLine();

            activeTrigger = this.getTrigger(userInput,triggers);

            if(activeTrigger != null) activeTrigger.getResponse();
            else if(!userInput.contains("quit")) this.printNoResponseMessage();

        } while (!userInput.contains("quit"));
        this.printGoodbyeMessage();
    }

    private Trigger getTrigger(String input,List<Trigger> triggerList) {

        input = input.toLowerCase();

        for (Trigger trigger : triggerList) {
            if(input.contains(trigger.getTriggerSequence().toLowerCase())){

                Trigger newTrigger = this.getTrigger(input,trigger.getTriggerList());

                if(newTrigger != null) return newTrigger;
                return trigger;

            }
        }

        return null;
    }

    public void addTrigger(Trigger trigger){
        this.triggers.add(trigger);
    }

}
