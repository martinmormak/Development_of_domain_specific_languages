package org.builder.methodchaining;


import org.main.ActionType;
import org.main.DialogChatbot;
import org.main.Response;
import org.main.Trigger;

import java.util.*;

public class MethodChainingBuilder {

    private static MethodChainingBuilder builder;
    private DialogChatbot dialogChatbot;
    private Trigger triggerObj;
    private Response responseObj;
    private int depth;
    private List<String> keywordList = new ArrayList<>();
    private List<Trigger> triggers = new ArrayList<>();
    private ActionType actionType;
    private boolean quitFunction = false;

    public static MethodChainingBuilder chatbot() {
        builder = new MethodChainingBuilder();
        return builder;
    }

    public MethodChainingBuilder name(String name) {
        this.dialogChatbot = new DialogChatbot(name);
        return this;
    }


    public MethodChainingBuilder welcome_message(String message) throws Exception {
        if (this.dialogChatbot == null) throw new Exception("Call chatbot naming function first");
        this.dialogChatbot.setWelcomeMessage(message);
        return this;
    }

    public MethodChainingBuilder goodbye_message(String message) throws Exception {
        if (this.dialogChatbot == null) throw new Exception("Call chatbot naming function first");
        this.dialogChatbot.setGoodbyeMessage(message);
        return this;
    }

    public MethodChainingBuilder no_response_message(String message) throws Exception {
        if (this.dialogChatbot == null) throw new Exception("Call chatbot naming function first");
        this.dialogChatbot.setNoResponseMessage(message);
        return this;
    }

    public MethodChainingBuilder trigger(int depth, String... keywordList) throws Exception {
        if (!this.keywordList.isEmpty()) throw new Exception("Response to previous function missing");
        if (depth < 1) {
            throw new IllegalArgumentException("Depth must be greater than 0");
        }
        if (depth > findDepth()) {
            throw new IllegalArgumentException("Invalid depth");
        }
        this.depth = depth;
        Collections.addAll(this.keywordList, keywordList);
        if (this.keywordList.size() == 0) throw new IllegalArgumentException("Keyword list cannot be empty");
        return this;

    }

    public MethodChainingBuilder exit_chatbot(String... keywordList) throws Exception {

//        if (depth > findDepth()) {
//            throw new IllegalArgumentException("Invalid depth");
//        }

        this.depth = 1;
        Collections.addAll(this.keywordList, keywordList);
        if (this.keywordList.size() == 0) throw new IllegalArgumentException("Keyword list cannot be empty");

        triggers.add(new Trigger(new Response(ActionType.QUIT, ""), this.keywordList));
        this.keywordList = null;
        quitFunction = true;
        return this;

    }


    public MethodChainingBuilder response(String response) throws Exception {
        if (this.keywordList.isEmpty()) throw new Exception("Trigger function must be called first");
        List<Trigger> buildTriggerList = triggers;
        for (int i = 1; i < depth; i++) {
            buildTriggerList = buildTriggerList.getLast().getTriggerList();
        }
        buildTriggerList.add(new Trigger(new Response(ActionType.PRINT, response), keywordList));
        this.keywordList.clear();
        return this;

    }

    private int findDepth() {
        int depthIndex = 1;
        List<Trigger> buildTriggerList = triggers;
        while (buildTriggerList.size() != 0) {
            buildTriggerList = buildTriggerList.getLast().getTriggerList();
            depthIndex++;
        }

        return depthIndex;
    }

    public MethodChainingBuilder activate() {
        if (this.dialogChatbot == null) {
            throw new IllegalArgumentException("Chatbot not initiated");
        }
        if (!quitFunction) {
            throw new IllegalArgumentException("Chatbot does not have a quit trigger");
        }
        dialogChatbot.addTrigger(triggers);
        dialogChatbot.activateChatbot();
        return this;
    }


}
