package org.server;

import org.core.DialogChatbot;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.main.MainAntlr.createDialogChatbot;

@SpringBootApplication
@Configuration
public class ChatBotServer {
    public static void main(String[] args) {
        SpringApplication.run(ChatBotServer.class);
    }

    @Bean
    public DialogChatbot dialogChatbot() {
        return createDialogChatbot();
    }
}
