package org.main;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n\n\n\n\n");
        List<String> list = new ArrayList<>();
        list.add("say");
        list.add("povedz");

        org.main.DialogChatbot dialogChatbot = new org.main.DialogChatbot("CHADbot","Welcome to the dialogChatbot. We aim to help you create a suitable chatbot for any purpose.");
        org.main.Trigger trigger  = new org.main.Trigger(new org.main.Response("Say what?","print"),list);
        trigger.addTrigger(new org.main.Trigger(new org.main.Response("Hello","print"),"hello"));
        dialogChatbot.addTrigger(trigger);
        dialogChatbot.addTrigger(new Trigger(new Response(ActionType.QUIT,""),"quit"));

        org.main.Trigger VD_SJ = new org.main.Trigger(new org.main.Response("Vývoj doménovo špefických jazykov je predmet na druhom stupni vysokoškolského štúdia v obore informatika na TUKE.","print"),"vdsj");
        VD_SJ.addTrigger(new org.main.Trigger(new org.main.Response("Počas semestra sú štyri odvzdania vašeho projektu a každé odovzdanie je za 10 bodov.","print"),"body"));
        dialogChatbot.addTrigger(VD_SJ);

        org.main.Trigger help = new Trigger(new Response("Try asking some questions about VDSJ or make me say Hello","print"),"help");
        dialogChatbot.addTrigger(help);

        dialogChatbot.activateChatbot();
    }
}