package org.main;

import org.builder.txtConverter.Converter;
import org.core.DialogChatbot;


public class MainConverter {
    public static void main(String[] args) {

        /*
        * TODO:
        *  1. Add a way to define welcomeMessage, GoodbyeMessage, noResponseMessage
        * */

        DialogChatbot chatbot = Converter.convertFileToChatBot("./templates/domain_specific_language.txt");
        chatbot.activateChatbot();
    }
}