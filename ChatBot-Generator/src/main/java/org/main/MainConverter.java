package org.main;

import org.builder.txtConverter.Converter;
import org.core.DialogChatbot;
import org.core.Trigger;

import java.util.List;


public class MainConverter {
    public static void main(String[] args) {

        /*
        * TODO:
        *  1. Add a way to define welcomeMessage, GoodbyeMessage, noResponseMessage
        * */

        List<Trigger> triggers = Converter.convertFileToChatBot("./templates/domain_specific_language.txt");
        DialogChatbot chatbot = new DialogChatbot(Converter.getName(), Converter.getWelcomeMessage(),Converter.getGoodbyeMessage(),Converter.getNoResponseMessage());

        System.out.println(Converter.getName());
        System.out.println(Converter.getWelcomeMessage());
        System.out.println(Converter.getGoodbyeMessage());
        System.out.println(Converter.getNoResponseMessage());

        for (Trigger trigger : triggers) chatbot.addTrigger(trigger);

        chatbot.activateChatbot();
    }
}