package org.builder.nestedfunctions;

import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.Trigger;
import org.exceptions.NestedFunctionsException;

import java.util.Arrays;
import java.util.List;

public class NestedFunctionsBuilder {
    static private DialogChatbot dialogChatbot;
    static private boolean quitAdded = false;

    public static void chatBot(String name, String welcomeMessage, String goodbyeMessage,
                               String noResponseMessage, Trigger... triggers) {
        dialogChatbot = new DialogChatbot(name, welcomeMessage, goodbyeMessage, noResponseMessage);

        if (triggers.length == 0)
            throw new NestedFunctionsException("There are not any triggers defined!");

        dialogChatbot.addTrigger(Arrays.stream(triggers).toList());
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

    public static Trigger trigger(String keywords, Response response, Trigger... triggers) {
        String[] keywordsSplit = keywords.split("\\s+");
        Trigger trigger = new Trigger(response, List.of(keywordsSplit));

        for (Trigger trig: triggers) {
            trigger.addTrigger(trig);
        }

        return trigger;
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
