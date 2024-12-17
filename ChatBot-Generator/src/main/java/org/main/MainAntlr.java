package org.main;

import antlr.DialogChatbotCustomListener;
import antlr.DialogChatbotLexer;
import antlr.DialogChatbotParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.core.DialogChatbot;

import java.io.IOException;

public class MainAntlr {

    public static void main(String[] args) {
        createDialogChatbot().activateChatbot();
    }

    public static DialogChatbot createDialogChatbot() {
        DialogChatbotLexer lexer;
        try {
            lexer = new DialogChatbotLexer(CharStreams.fromFileName("./templates/weather_report.txt"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        DialogChatbotParser parser = new DialogChatbotParser(tokens);
        ParseTree tree = parser.chatbot();
        ParseTreeWalker treeWalker = new ParseTreeWalker();
        DialogChatbotCustomListener listener = new DialogChatbotCustomListener();
        treeWalker.walk(listener, tree);

        DialogChatbot dialogChatBot = listener.getDialogChatbot();
        dialogChatBot.validate();

        return dialogChatBot;
    }
}
