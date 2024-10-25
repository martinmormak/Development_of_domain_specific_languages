package org.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DialogChatbot {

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

        Scanner input = new Scanner(System.in);

        Trigger activeTrigger;
        String userInput;

        do {
            userInput = getUserInput(input);

            activeTrigger = this.getTrigger(userInput,triggers);

            if(activeTrigger == null || activeTrigger.getActionType() == null){
                this.printNoResponseMessage();
                continue;
            }
            else if(activeTrigger.getActionType() == ActionType.QUIT) break;

            activeTrigger.getResponse();
            if(activeTrigger.getActionType() == ActionType.ENGAGE) this.engage(input,activeTrigger);

        } while (true);

        this.printGoodbyeMessage();
    }

    private void engage(Scanner input,Trigger oldTrigger){
        if(oldTrigger == null || oldTrigger.getActionType() == null) return;

        String userInput = getUserInput(input);

        Trigger activeTrigger = this.getTrigger(userInput, oldTrigger.getTriggerList());

        if(activeTrigger == null || activeTrigger.getActionType() == null){
            this.printNoResponseMessage();
            return;
        }
        else if(activeTrigger.getActionType() == ActionType.QUIT) return;

        activeTrigger.getResponse();
        if(activeTrigger.getActionType() == ActionType.ENGAGE) this.engage(input,activeTrigger);

    }

    private Trigger getTrigger(String input,List<Trigger> triggerList) {

        input = input.toLowerCase();

        for (Trigger trigger : triggerList) {

            if(!trigger.matchesSequence(input)) continue;

            Trigger newTrigger = this.getTrigger(input,trigger.getTriggerList());

            if(newTrigger != null) return newTrigger;
            return trigger;
        }

        return null;
    }

    private static String getUserInput(Scanner input) {
        System.out.print("# ");
        return input.nextLine();
    }

    public void addTrigger(Trigger trigger){
        this.triggers.add(trigger);
    }

    public void addTrigger(List<Trigger> triggers){
        this.triggers.addAll(triggers);
    }

    public void setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
    }

    public void setNoResponseMessage(String noResponseMessage) {
        this.noResponseMessage = noResponseMessage;
    }

    public void setGoodbyeMessage(String goodbyeMessage) {
        this.goodbyeMessage = goodbyeMessage;
    }



}
