package org.builder.functionsequence;

import org.core.ActionType;
import org.exceptions.FunctionSequenceException;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.TriggerResponseMapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FunctionSequenceBuilder {

    static private DialogChatbot dialogChatBot;
    static private final List<TriggerResponseMapper> triggerResponseMapperList = new ArrayList<>();
    static private List<TriggerResponseMapper> deepestTriggerResponseMapperList;
    static private final List<String> keywordsList = new ArrayList<>();
    static private int level = -1;
    static private boolean quitAdded = false;

    public static void trigger(int level, String... keywords) {
        if (level < 0)
            throw new FunctionSequenceException("Depth cannot be smaller than zero!");
        else if (!keywordsList.isEmpty())
            throw new FunctionSequenceException("Previous trigger was not mapped to response!");

        FunctionSequenceBuilder.level = level;
        Collections.addAll(keywordsList, keywords);
        validateDepth();
    }

    public static void trigger(String... keywords) {
        if (level == -1)
            throw new FunctionSequenceException("Depth is not defined!");
        if (!keywordsList.isEmpty())
            throw new FunctionSequenceException("Previous trigger was not mapped to response!");
        Collections.addAll(keywordsList,keywords);
    }

    public static void response(String responseText) {
        createTriggerResponseMapper(responseText, ActionType.RESPOND);
    }

    public static void engage(String responseText) {
        createTriggerResponseMapper(responseText, ActionType.QUESTION);
    }

    private static void createTriggerResponseMapper(String responseText, ActionType actionType) {
        if (keywordsList.isEmpty())
            throw new FunctionSequenceException("There is no trigger to map the response!");

        Response response = new Response(responseText, actionType);
        deepestTriggerResponseMapperList.add(new TriggerResponseMapper(response, keywordsList));

        keywordsList.clear();
    }

    public static void chatBot(String name) {
        dialogChatBot = new DialogChatbot(name);
    }

    public static void welcomeMessage(String message) {
        if (dialogChatBot == null)
            throw new FunctionSequenceException("Chat-bot is not declared!");

        dialogChatBot.setWelcomeMessage(message);
    }

    public static void goodbyeMessage(String message) {
        if (dialogChatBot == null)
            throw new FunctionSequenceException("Chat-bot is not declared!");

        dialogChatBot.setGoodbyeMessage(message);
    }

    public static void noResponseMessage(String message) {
        if (dialogChatBot == null)
            throw new FunctionSequenceException("Chat-bot is not declared!");

        dialogChatBot.setNoResponseMessage(message);
    }

    public static void quit(String message) {
        triggerResponseMapperList.add(new TriggerResponseMapper(new Response(ActionType.QUIT), message));
        quitAdded = true;
    }

    public static void initializeChatBot() {
        if (dialogChatBot == null)
            throw new FunctionSequenceException("Chat-bot is not declared!");
        else if (!quitAdded)
            throw new FunctionSequenceException("There is no command for quitting!");

        dialogChatBot.addTrigger(triggerResponseMapperList);
        dialogChatBot.activateChatbot();
    }

    private static TriggerResponseMapper getLast(List<TriggerResponseMapper> triggerResponseMapperList) {
        return triggerResponseMapperList.get(triggerResponseMapperList.size() - 1);
    }

    private static void validateDepth() {
        List<TriggerResponseMapper> triggerResponseMappers = triggerResponseMapperList;

        for (int curLevel = 0; curLevel < level; curLevel++) {
            if (triggerResponseMappers.isEmpty())
                throw new FunctionSequenceException("Invalid depth!");
            triggerResponseMappers = getLast(triggerResponseMappers).getTriggerResponseMapperList();
        }

        deepestTriggerResponseMapperList = triggerResponseMappers;
    }
}