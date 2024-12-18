package org.core;

import org.exceptions.DialogBotException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DialogChatbot {

    private String welcomeMessage;
    private String goodbyeMessage;
    private final String chatBotName;
    private String noResponseMessage;
    private final List<TriggerResponseMapper> triggerResponseMappers = new ArrayList<>();

    private  List<TriggerResponseMapper> currentTriggerResponseMappers;
    private ActionType previousResponseActionType = null;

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
        if(welcomeMessage != null && !welcomeMessage.isEmpty()) System.out.println(welcomeMessage);
        else System.out.println("Welcome to " + chatBotName + "!");
    }

    private void printGoodbyeMessage() {
        if(goodbyeMessage != null && !goodbyeMessage.isEmpty()) System.out.println(goodbyeMessage);
        else System.out.println("Goodbye! Thanks for using " + chatBotName + "!");
    }

    private void printNoResponseMessage() {
        if(noResponseMessage != null && !noResponseMessage.isEmpty()) System.out.println(noResponseMessage);
        else System.out.println("At this time cannot provide an answer to this specific prompt!");
    }

    public void activateChatbot(){

        this.printWelcomeMessage();

        Scanner input = new Scanner(System.in);

        TriggerResponseMapper activeTriggerResponseMapper;
        String userInput;

        do {
            userInput = getUserInput(input);

            activeTriggerResponseMapper = this.getTrigger(userInput, triggerResponseMappers);

            if(activeTriggerResponseMapper == null || activeTriggerResponseMapper.getActionType() == null){
                this.printNoResponseMessage();
                continue;
            }
            else if(activeTriggerResponseMapper.getActionType() == ActionType.QUIT) break;

            activeTriggerResponseMapper.getResponse();
            if(activeTriggerResponseMapper.getActionType() == ActionType.QUESTION) this.engage(input, activeTriggerResponseMapper);

        } while (true);

        this.printGoodbyeMessage();
    }

    public String getResponse(String prompt) {
        System.out.println(previousResponseActionType);
        TriggerResponseMapper activeTriggerResponseMapper = this.getTrigger(prompt, currentTriggerResponseMappers);
        if(activeTriggerResponseMapper == null || activeTriggerResponseMapper.getActionType() == null){
            if (previousResponseActionType == ActionType.QUESTION) {
                currentTriggerResponseMappers = triggerResponseMappers;
                previousResponseActionType = null;
                return getResponse(prompt);
            }
            return this.noResponseMessage;
        }
        else if(activeTriggerResponseMapper.getActionType() == ActionType.QUIT)  {
            return this.goodbyeMessage;
        }

        if (activeTriggerResponseMapper.getActionType() != ActionType.QUESTION ||
            activeTriggerResponseMapper.getTriggerResponseMapperList().isEmpty()) {
            currentTriggerResponseMappers = triggerResponseMappers;
        } else {
            currentTriggerResponseMappers = activeTriggerResponseMapper.getTriggerResponseMapperList();
        }

        previousResponseActionType = activeTriggerResponseMapper.getActionType();
        return activeTriggerResponseMapper.getResponseObject().getResponseText();
    }

    private void engage(Scanner input, TriggerResponseMapper oldTriggerResponseMapper){
        if(oldTriggerResponseMapper == null || oldTriggerResponseMapper.getActionType() == null) return;

        String userInput = getUserInput(input);

        TriggerResponseMapper activeTriggerResponseMapper = this.getTrigger(userInput, oldTriggerResponseMapper.getTriggerResponseMapperList());

        if(activeTriggerResponseMapper == null || activeTriggerResponseMapper.getActionType() == null){
            this.printNoResponseMessage();
            return;
        }
        else if(activeTriggerResponseMapper.getActionType() == ActionType.QUIT) return;

        activeTriggerResponseMapper.getResponse();
        if(activeTriggerResponseMapper.getActionType() == ActionType.QUESTION) {
            this.engage(input, activeTriggerResponseMapper);
        }
    }

    private TriggerResponseMapper getTrigger(String input, List<TriggerResponseMapper> triggerResponseMapperList) {

        input = input.toLowerCase();

        List<DepthTriggerResponseMapperPair> depthTriggerResponseMapperPairList = new ArrayList<>();
        for (TriggerResponseMapper triggerResponseMapper : triggerResponseMapperList) {

            if(!triggerResponseMapper.matchesSequence(input)) continue;
            depthTriggerResponseMapperPairList.addAll(this.getTRMLIST(0, input, triggerResponseMapper));
        }

        return getDeepestTriggerResponseMapper(depthTriggerResponseMapperPairList);
    }

    private List<DepthTriggerResponseMapperPair> getTRMLIST(int depth, String input, TriggerResponseMapper trm){
        List<TriggerResponseMapper> triggerResponseMapperList = trm.getTriggerResponseMapperList();
        List<DepthTriggerResponseMapperPair> newTriggerResponseMapper = new ArrayList<>();

        for (TriggerResponseMapper triggerResponseMapper : triggerResponseMapperList) {

            if(!triggerResponseMapper.matchesSequence(input)) continue;
            newTriggerResponseMapper.addAll(this.getTRMLIST(++depth, input, triggerResponseMapper));
        }

        if(newTriggerResponseMapper.isEmpty()) newTriggerResponseMapper.add(new DepthTriggerResponseMapperPair(depth,trm)) ;
        return newTriggerResponseMapper;
    }

    private TriggerResponseMapper getDeepestTriggerResponseMapper(List<DepthTriggerResponseMapperPair> depthTriggerResponseMapperPairList){
        if(depthTriggerResponseMapperPairList == null || depthTriggerResponseMapperPairList.isEmpty()) return null;

        DepthTriggerResponseMapperPair depthTriggerResponseMapperPair = depthTriggerResponseMapperPairList.get(0);
        for (DepthTriggerResponseMapperPair dtrmp : depthTriggerResponseMapperPairList) {
            if(dtrmp.depth() > depthTriggerResponseMapperPair.depth()) depthTriggerResponseMapperPair = dtrmp;
        }

        return depthTriggerResponseMapperPair.triggerResponseMapper();
    }

    private static String getUserInput(Scanner input) {
        System.out.print("# ");
        return input.nextLine();
    }

    public void validate(){

        // Check if variables contain values
        if(welcomeMessage == null || welcomeMessage.isEmpty()) throw  new DialogBotException("Welcome message not set");
        else if(goodbyeMessage == null || goodbyeMessage.isEmpty()) throw  new DialogBotException("Goodbye message not set");
        else if(noResponseMessage == null || noResponseMessage.isEmpty()) throw  new DialogBotException("No response message not set");
        else if(chatBotName == null || chatBotName.isEmpty()) throw  new DialogBotException("Chatbot name not set");

        // Check if there are any triggers
        if(triggerResponseMappers.isEmpty()) throw  new DialogBotException("There are no trigger mappers in dialog chatbot");

        // Validate trigger mapper objects
        for(TriggerResponseMapper triggerResponseMapper : triggerResponseMappers){
            triggerResponseMapper.validate();
        }

        // Check if there is a not nested keyword mapped for quitting
        if(!canExit(triggerResponseMappers)) throw new DialogBotException("No keyword is mapped to exit the dialog");

    }


    public void addTrigger(TriggerResponseMapper triggerResponseMapper){
        this.triggerResponseMappers.add(triggerResponseMapper);
        currentTriggerResponseMappers = triggerResponseMappers;
    }

    public void addTrigger(List<TriggerResponseMapper> triggerResponseMappers){
        this.triggerResponseMappers.addAll(triggerResponseMappers);
        currentTriggerResponseMappers = triggerResponseMappers;
    }

    public void setWelcomeMessage(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
    }

    public String getWelcomeMessage() {
        return this.welcomeMessage;
    }

    public void setNoResponseMessage(String noResponseMessage) {
        this.noResponseMessage = noResponseMessage;
    }

    public void setGoodbyeMessage(String goodbyeMessage) {
        this.goodbyeMessage = goodbyeMessage;
    }

    public String getGoodbyeMessage() {
        return this.goodbyeMessage;
    }

    private boolean canExit(List<TriggerResponseMapper> triggerResponseMappers){

        for(TriggerResponseMapper triggerResponseMapper : triggerResponseMappers){
            if (triggerResponseMapper.getActionType() == ActionType.QUIT) return true;
        }

        return false;
    }
}
