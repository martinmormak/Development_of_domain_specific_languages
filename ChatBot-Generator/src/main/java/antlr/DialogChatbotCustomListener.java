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
    private List<String> keywordList = new ArrayList<>();

    public DialogChatbot getDialogChatbot() {
        dialogChatbot.addTrigger(triggerResponseMapperList);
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

        for(DialogChatbotParser.KeywordContext keyword : ctx.keyword())
            keywords.add(keyword.STRING().getText().trim());

        String response = ctx.response().STRING().getText();

        ActionType action = ActionType.RESPOND;
        if(response.charAt(response.length() - 1) == '?') action = ActionType.QUESTION;

        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(response,action),keywords);

        int dashCount = ctx.dashes().getText().length();

        if(triggerResponseMapperList.isEmpty() || dashCount == 0) {
            triggerResponseMapperList.add(triggerResponseMapper);
            return;
        }

        int lastIndex = triggerResponseMapperList.size() - 1;
        TriggerResponseMapper visitedTRM = triggerResponseMapperList.get(lastIndex);
        for (int level = 1; level < dashCount; level++) {

            if (visitedTRM.getTriggerResponseMapperList().isEmpty()) continue;

            int visitedLastIndex = visitedTRM.getTriggerResponseMapperList().size() - 1;
            visitedTRM = visitedTRM.getTriggerResponseMapperList().get(visitedLastIndex);
        }

        visitedTRM.getTriggerResponseMapperList().add(triggerResponseMapper);
    }

    @Override
    public void exitQuitDefined(DialogChatbotParser.QuitDefinedContext ctx) {

        List<String> keywords = new ArrayList<>();

        for(DialogChatbotParser.KeywordContext keyword : ctx.keyword())
            keywords.add(keyword.STRING().getText().trim());

        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(null,ActionType.QUIT),keywords);
        dialogChatbot.addTrigger(triggerResponseMapper);
    }

    @Override
    public void enterKeyword(DialogChatbotParser.KeywordContext ctx) {
        keywordList.add(ctx.STRING().getText().trim());
    }

}
