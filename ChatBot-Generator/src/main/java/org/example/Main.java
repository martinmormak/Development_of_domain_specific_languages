package org.example;

import org.main.DialogChatbot;
import org.main.Trigger;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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