package org.server;

import com.fasterxml.jackson.databind.util.JSONPObject;
import org.core.DialogChatbot;
import org.json.JSONObject;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.context.WebApplicationContext;

import static org.main.MainAntlr.createDialogChatbot;

@Controller
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ChatBotController {

    private final DialogChatbot dialogChatbot;

    public ChatBotController() {
        dialogChatbot = createDialogChatbot();
    }

    @CrossOrigin
    @PostMapping("/prompt")
    public ResponseEntity<String> executePrompt(@RequestBody String input) {
        JSONObject json = new JSONObject(input);
        String response = dialogChatbot.getResponse(json.getString("input"));
        return ResponseEntity.ok(response);
    }

    @CrossOrigin
    @GetMapping("/welcomeMessage")
    public ResponseEntity<String> getWelcomeMessage() {
        return ResponseEntity.ok(dialogChatbot.getWelcomeMessage());
    }

}
