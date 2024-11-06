package org.main;


import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.TriggerResponseMapper;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n\n\n\n\n");
        List<String> list = new ArrayList<>();
        list.add("say");
        list.add("povedz");

        DialogChatbot dialogChatbot = new DialogChatbot("CHADbot","Welcome to the dialogChatbot. We aim to help you create a suitable chatbot for any purpose.");
        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response("Say what?",ActionType.QUESTION),list);
        triggerResponseMapper.addMapper(new TriggerResponseMapper(new Response("Hello there",ActionType.RESPOND),"hello"));
        dialogChatbot.addTrigger(triggerResponseMapper);
        dialogChatbot.addTrigger(new TriggerResponseMapper(new Response( ActionType.QUIT),"quit"));

        TriggerResponseMapper VD_SJ = new TriggerResponseMapper(new Response("Vývoj doménovo špefických jazykov je predmet na druhom stupni vysokoškolského štúdia v obore informatika na TUKE.",ActionType.RESPOND),"vdsj");
        VD_SJ.addMapper(new TriggerResponseMapper(new Response("Počas semestra sú štyri odvzdania vašeho projektu a každé odovzdanie je za 10 bodov.",ActionType.RESPOND),"body"));
        dialogChatbot.addTrigger(VD_SJ);

        TriggerResponseMapper help = new TriggerResponseMapper(new Response("Try asking some questions about VDSJ or make me say Hello",ActionType.RESPOND),"help");
        dialogChatbot.addTrigger(help);

        dialogChatbot.activateChatbot();
    }
}