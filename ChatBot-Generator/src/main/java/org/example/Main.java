package org.example;

import org.exceptions.ConverterException;
import org.main.DialogChatbot;
import org.main.Trigger;

import java.util.List;


public class Main {
    public static void main(String[] args) {

        /*
        * TODO:
        *  1. Implement multiple triggers having same response
        *  2. Implement multiple syntaxes for our DSL
        *  3. Create example triggers and responses for testing
        * */

        List<Trigger> triggers = Converter.convertFileToChatBot("./templates/domain_specific_language.txt");
        DialogChatbot chatbot = new DialogChatbot("Test Bot", "Hello my name is TestBOT","See you next time");

        for (Trigger trigger : triggers) {
            chatbot.addTrigger(trigger);
        }

        chatbot.activateChatbot();

    }
}