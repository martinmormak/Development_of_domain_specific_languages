package org.main;

import org.builder.txtConverter.Converter;
import org.core.DialogChatbot;


public class MainConverter {
    public static void main(String[] args) {
        DialogChatbot chatbot = Converter.convertFileToChatBot("./templates/domain_specific_language.txt");
        chatbot.activateChatbot();
    }
}