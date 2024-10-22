package org.builder.functionsequence;

import org.main.DialogChatbot;
import org.main.Response;
import org.main.Trigger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FunctionSequenceBuilder {
    static private DialogChatbot dialogChatbot;

    static private List<Trigger> triggerList = new ArrayList<>();

    static private List<String> keywordsList = new ArrayList<>();

    static private int level;

    public static void trigger(int level, String... keywords) {
        keywordsList.clear();
        FunctionSequenceBuilder.level = level;
        Collections.addAll(keywordsList, keywords);
    }

    public static void trigger(String... keywords) {
        keywordsList.clear();
        Collections.addAll(keywordsList,keywords);
    }

    public static void response(String responseText) throws FunctionSequenceException {
        if (keywordsList.isEmpty()) {
            throw new FunctionSequenceException("There is no trigger to map the response!");
        }

        Trigger nextTrigger;
        List<Trigger> triggers = triggerList;
        for (int i = 0; i < level; i++) {
            nextTrigger = triggers.get(triggers.size() - 1);
            triggers = nextTrigger.getTriggerList();
        }

        Response response = new Response(responseText, "print");
        triggers.add(new Trigger(response, keywordsList));
    }

    public static void chatbot(String name) {
        dialogChatbot = new DialogChatbot(name);
    }

    public static void welcomeMessage(String message) throws FunctionSequenceException {
        if (dialogChatbot == null) {
            throw new FunctionSequenceException("There is no chatbot declared!");
        }
        dialogChatbot.setWelcomeMessage(message);
    }

    public static void goodbyeMessage(String message) throws FunctionSequenceException {
        if (dialogChatbot == null) {
            throw new FunctionSequenceException("There is no chatbot declared!");
        }
        dialogChatbot.setGoodbyeMessage(message);
    }

    public static void initializeChatbot() {

    }
}