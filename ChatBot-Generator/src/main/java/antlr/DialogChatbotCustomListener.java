package antlr;

import org.core.ActionType;
import org.core.DialogChatbot;
import org.core.Response;
import org.core.TriggerResponseMapper;

import java.util.ArrayList;
import java.util.List;

public class DialogChatbotCustomListener extends DialogChatbotBaseListener {
    private DialogChatbot dialogChatbot;
    private final List<TriggerResponseMapper> triggerResponseMapperList = new ArrayList<>();

    public DialogChatbot getDialogChatbot() {
        return dialogChatbot;
    }

    @Override
    public void exitName(DialogChatbotParser.NameContext ctx) {
        dialogChatbot = new DialogChatbot(ctx.STRING().getText());
    }

    @Override
    public void exitIntro(DialogChatbotParser.IntroContext ctx) {
        dialogChatbot.setWelcomeMessage(ctx.STRING().getText());
    }

    @Override
    public void exitOutro(DialogChatbotParser.OutroContext ctx) {
        dialogChatbot.setGoodbyeMessage(ctx.STRING().getText());
    }

    @Override
    public void exitNoResponse(DialogChatbotParser.NoResponseContext ctx) {
        dialogChatbot.setNoResponseMessage(ctx.STRING().getText());
    }

    @Override
    public void enterResponseDefined(DialogChatbotParser.ResponseDefinedContext ctx) {
        List<String> keywords = new ArrayList<>();
        for(DialogChatbotParser.KeywordContext keyword : ctx.keyword()) {
            keywords.add(keyword.STRING().getText().trim());
        }
        String response = ctx.response().STRING().getText();
        ActionType action = ActionType.RESPOND;
        if(response.charAt(response.length()-1) == '?') {
            action = ActionType.QUESTION;
        }
        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(response,action),keywords);

        int dashes = ctx.dashes().getText().length();

        if(triggerResponseMapperList.isEmpty() || dashes==0)
            triggerResponseMapperList.add(triggerResponseMapper);
        else {
            TriggerResponseMapper lastVisitedTRM = triggerResponseMapperList.get(triggerResponseMapperList.size() - 1);
            for (int level = 1; level < dashes; level++) {
                if (!lastVisitedTRM.getTriggerResponseMapperList().isEmpty()) {
                    lastVisitedTRM = lastVisitedTRM.getTriggerResponseMapperList().get(lastVisitedTRM.getTriggerResponseMapperList().size() - 1);
                }
            }
            lastVisitedTRM.getTriggerResponseMapperList().add(triggerResponseMapper);
        }
    }

    @Override
    public void exitQuitDefined(DialogChatbotParser.QuitDefinedContext ctx) {
        List<String> keywords = new ArrayList<>();
        for(DialogChatbotParser.KeywordContext keyword : ctx.keyword()) {
            keywords.add(keyword.STRING().getText().trim());
        }

        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(null,ActionType.QUIT),keywords);
        triggerResponseMapperList.add(triggerResponseMapper);
        dialogChatbot.addTrigger(triggerResponseMapperList);
    }
}
