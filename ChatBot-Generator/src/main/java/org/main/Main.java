package org.main;


public class Main {
    public static void main(String[] args) {

        DialogChatbot dialogChatbot = new DialogChatbot("CHADbot","Welcome to the dialogChatbot. We aim to help you create a suitable chatbot for any purpose.");
        Trigger trigger  = new Trigger(new Response("Say what?","print"),"say");
        trigger.addTrigger(new Trigger(new Response("Hello","print"),"hello"));
        dialogChatbot.addTrigger(trigger);

        Trigger VD_SJ = new Trigger(new Response("Vývoj doménovo špefických jazykov je predmet na druhom stupni vysokoškolského štúdia v obore informatika na TUKE.","print"),"vdsj");
        VD_SJ.addTrigger(new Trigger(new Response("Počas semestra sú štyri odvzdania vašeho projektu a každé odovzdanie je za 10 bodov.","print"),"body"));
        dialogChatbot.addTrigger(VD_SJ);

        dialogChatbot.activateChatbot();
    }
}