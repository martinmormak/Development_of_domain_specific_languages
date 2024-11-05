package org.builder.nestedfunctions;

import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.TriggerResponseMapper;
import org.exceptions.NestedFunctionsException;

import java.util.Arrays;
import java.util.List;

public class NestedFunctionsBuilder {
    static private DialogChatbot dialogChatbot;
    static private boolean quitAdded = false;

    public static void chatBot(String name, String welcomeMessage, String goodbyeMessage,
                               String noResponseMessage, TriggerResponseMapper... triggerResponseMappers) {
        dialogChatbot = new DialogChatbot(name, welcomeMessage, goodbyeMessage, noResponseMessage);

        if (triggerResponseMappers.length == 0)
            throw new NestedFunctionsException("There are not any triggers defined!");

        dialogChatbot.addTrigger(Arrays.stream(triggerResponseMappers).toList());
    }

    public static String welcomeMessage(String message) {
        return message;
    }

    public static String goodbyeMessage(String message) {
        return message;
    }

    public static String noResponseMessage(String message) {
        return message;
    }

    public static TriggerResponseMapper trigger(String keywords, Response response, TriggerResponseMapper... triggerResponseMappers) {
        String[] keywordsSplit = keywords.split("\\s+");
        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(response, List.of(keywordsSplit));

        for (TriggerResponseMapper trig: triggerResponseMappers) {
            triggerResponseMapper.addMapper(trig);
        }

        return triggerResponseMapper;
    }

    public static TriggerResponseMapper quit(String keywords) {
        String[] keywordsSplit = keywords.split("\\s+");
        return new TriggerResponseMapper(new Response("", ActionType.QUIT),
                List.of(keywordsSplit));
    }

    public static Response response(String message) {
        return new Response(message, ActionType.PRINT);
    }

    public static Response response(String message, ActionType actionType) {
        if (actionType == ActionType.QUIT)
            quitAdded = true;

        return new Response(message, actionType);
    }

    public static void activateChatbot() {
        if (!quitAdded)
            throw new NestedFunctionsException("There is no command for quitting!");

        dialogChatbot.activateChatbot();
    }
}
