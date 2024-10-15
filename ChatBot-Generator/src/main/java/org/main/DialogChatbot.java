package org.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DialogChatbot {

    private String welcomeMessage;
    private String goodbyeMessage;
    private final String chatBotName;
    private final List<Trigger> triggers = new ArrayList<>();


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

    public void activateChatbot(){

        this.printWelcomeMessage();

        Trigger activeTrigger;
        Scanner input = new Scanner(System.in);
        String userInput;

        do {
            userInput = input.nextLine();

            activeTrigger = this.getTrigger(userInput,triggers);

            if(activeTrigger != null) activeTrigger.getResponse();

        } while (!userInput.contains("quit"));
        this.printGoodbyeMessage();
    }

    private Trigger getTrigger(String input,List<Trigger> triggerList) {

        for (Trigger trigger : triggerList) {
            if(input.contains(trigger.getTriggerSequence())){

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
