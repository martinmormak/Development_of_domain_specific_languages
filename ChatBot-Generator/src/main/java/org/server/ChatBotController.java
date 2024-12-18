package org.server;

import com.fasterxml.jackson.databind.util.JSONPObject;
import org.core.DialogChatbot;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.context.WebApplicationContext;

import java.util.HashMap;
import java.util.Map;

import static org.main.MainAntlr.createDialogChatbot;

@Controller
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ChatBotController {

    private final DialogChatbot dialogChatbot;

    public ChatBotController(DialogChatbot dialogChatbot) {
        this.dialogChatbot = dialogChatbot;
    }

    @CrossOrigin
    @PostMapping("/prompt")
    public ResponseEntity<Map<String, String>> executePrompt(@RequestBody String input) {
        JSONObject json = new JSONObject(input);

        Map<String, String> responseJson = new HashMap<>();
        responseJson.put("response", dialogChatbot.getResponse(json.getString("input")));

        responseJson.put("quit", "false");
        if (responseJson.get("response").equals(dialogChatbot.getGoodbyeMessage())) {
            responseJson.put("quit", "true");
        }
        return ResponseEntity.ok(responseJson);
    }

    @CrossOrigin
    @GetMapping("/welcomeMessage")
    public ResponseEntity<String> getWelcomeMessage() {
        return ResponseEntity.ok(dialogChatbot.getWelcomeMessage());
    }

}
