package org.builder.methodchaining;


import org.core.TriggerResponseMapper;
import org.exceptions.MethodChainingBuilderException;
import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;

import java.util.*;

public class MethodChainingBuilder {

    private DialogChatbot dialogChatbot;
    private int depth;
    private List<String> keywordList = new ArrayList<>();
    private final List<TriggerResponseMapper> triggers = new ArrayList<>();
    private boolean quitFunction = false;

    public static MethodChainingBuilder chatbot() {
        return new MethodChainingBuilder();
    }

    public MethodChainingBuilder name(String name) {

        this.dialogChatbot = new DialogChatbot(name);

        return this;
    }


    public MethodChainingBuilder welcome_message(String message) {
        if (this.dialogChatbot == null) throw new MethodChainingBuilderException("Call chat-bot naming function first");

        this.dialogChatbot.setWelcomeMessage(message);

        return this;
    }

    public MethodChainingBuilder goodbye_message(String message) {
        if (this.dialogChatbot == null) throw new MethodChainingBuilderException("Call chat-bot naming function first");

        this.dialogChatbot.setGoodbyeMessage(message);

        return this;
    }

    public MethodChainingBuilder no_response_message(String message) {
        if (this.dialogChatbot == null) throw new MethodChainingBuilderException("Call chat-bot naming function first");

        this.dialogChatbot.setNoResponseMessage(message);

        return this;
    }

    public MethodChainingBuilder trigger(int depth, String... keywordList) {

        if (!this.keywordList.isEmpty()) throw new MethodChainingBuilderException("Response to previous trigger is missing!");
        else if (depth < 0) throw new MethodChainingBuilderException("Depth must be at least 0");
        else if (depth > findDepth()) throw new MethodChainingBuilderException("Invalid depth!");

        this.depth = depth;

        Collections.addAll(this.keywordList, keywordList);

        if (this.keywordList.isEmpty()) throw new MethodChainingBuilderException("Keyword list cannot be empty!");

        return this;

    }

    public MethodChainingBuilder trigger(String... keywordList) {

        if (!this.keywordList.isEmpty()) throw new MethodChainingBuilderException("Response to previous trigger is missing!");

        Collections.addAll(this.keywordList, keywordList);

        if (this.keywordList.isEmpty()) throw new MethodChainingBuilderException("Keyword list cannot be empty!");

        return this;

    }

    public MethodChainingBuilder exit_chatbot(String... keywordList) {

        this.depth = 0;

        Collections.addAll(this.keywordList, keywordList);

        if (this.keywordList.isEmpty()) throw new IllegalArgumentException("Keyword list cannot be empty!");

        triggers.add(new TriggerResponseMapper(new Response("", ActionType.QUIT), this.keywordList));

        this.keywordList = null;
        quitFunction = true;

        return this;
    }


    public MethodChainingBuilder response(String response) {
        if (this.keywordList.isEmpty()) throw new MethodChainingBuilderException("Trigger function must be called first!");

        List<TriggerResponseMapper> buildTriggerList = triggers;
        for (int level = 0; level < depth; level++) {
            buildTriggerList = buildTriggerList.get(buildTriggerList.size() - 1).getTriggerResponseMapperList();
        }

        buildTriggerList.add(new TriggerResponseMapper(new Response(response, ActionType.RESPOND), keywordList));
        this.keywordList.clear();

        return this;

    }

    private int findDepth() {
        int depthIndex = 0;
        List<TriggerResponseMapper> buildTriggerList = triggers;
        while (!buildTriggerList.isEmpty()) {
            buildTriggerList = buildTriggerList.get(buildTriggerList.size() - 1).getTriggerResponseMapperList();
            depthIndex++;
        }

        return depthIndex;
    }

    public MethodChainingBuilder get() {

        if (this.dialogChatbot == null) throw new MethodChainingBuilderException("Chat-bot was not initiated!");
        else if (!quitFunction) throw new MethodChainingBuilderException("Chat-bot does not have a quit trigger!");

        dialogChatbot.addTrigger(triggers);
        return this;
    }

    public void activate(){
        dialogChatbot.activateChatbot();
    }


}
