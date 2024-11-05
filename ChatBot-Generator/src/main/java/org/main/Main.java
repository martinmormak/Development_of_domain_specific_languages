package org.main;


import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.Trigger;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n\n\n\n\n");
        List<String> list = new ArrayList<>();
        list.add("say");
        list.add("povedz");

        DialogChatbot dialogChatbot = new DialogChatbot("CHADbot","Welcome to the dialogChatbot. We aim to help you create a suitable chatbot for any purpose.");
        Trigger trigger  = new Trigger(new Response("Say what?",ActionType.ENGAGE),list);
        trigger.addTrigger(new Trigger(new Response("Hello there",ActionType.PRINT),"hello"));
        dialogChatbot.addTrigger(trigger);
        dialogChatbot.addTrigger(new Trigger(new Response( ActionType.QUIT),"quit"));

        Trigger VD_SJ = new Trigger(new Response("Vývoj doménovo špefických jazykov je predmet na druhom stupni vysokoškolského štúdia v obore informatika na TUKE.",ActionType.PRINT),"vdsj");
        VD_SJ.addTrigger(new Trigger(new Response("Počas semestra sú štyri odvzdania vašeho projektu a každé odovzdanie je za 10 bodov.",ActionType.PRINT),"body"));
        dialogChatbot.addTrigger(VD_SJ);

        Trigger help = new Trigger(new Response("Try asking some questions about VDSJ or make me say Hello",ActionType.PRINT),"help");
        dialogChatbot.addTrigger(help);

        dialogChatbot.activateChatbot();
    }
}