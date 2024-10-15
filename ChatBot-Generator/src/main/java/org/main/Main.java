package org.main;


public class Main {
    public static void main(String[] args) {

        DialogChatbot dialogChatbot = new DialogChatbot("CHADbot","Welcome to the dialogChatbot. We aim to help you create a suitable chatbot for any purpose.");
        Trigger trigger  = new Trigger(new Response("Say what?","print"),"say");
        trigger.addTrigger(new Trigger(new Response("Hello","print"),"say hello"));
        dialogChatbot.addTrigger(trigger);

        dialogChatbot.activateChatbot();
    }
}