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
    private String responseString;
    private ActionType actionType;
    private final List<String> keywordList = new ArrayList<>();
    private  int dashCount = 0;

    public DialogChatbot getDialogChatbot() {
        dialogChatbot.addTrigger(triggerResponseMapperList);
        return dialogChatbot;
    }

    @Override
    public void enterName(DialogChatbotParser.NameContext ctx) {
        dialogChatbot = new DialogChatbot(ctx.STRING().getText());
    }

    @Override
    public void enterIntro(DialogChatbotParser.IntroContext ctx) {
        dialogChatbot.setWelcomeMessage(ctx.STRING().getText());
    }

    @Override
    public void enterOutro(DialogChatbotParser.OutroContext ctx) {
        dialogChatbot.setGoodbyeMessage(ctx.STRING().getText());
    }

    @Override
    public void enterNoResponse(DialogChatbotParser.NoResponseContext ctx) {
        dialogChatbot.setNoResponseMessage(ctx.STRING().getText());
    }

    @Override
    public void enterResponse(DialogChatbotParser.ResponseContext ctx) {
        responseString = ctx.STRING().getText();

        if(responseString.charAt(responseString.length() - 1) == '?') actionType = ActionType.QUESTION;
        else actionType = ActionType.RESPOND;
    }

    @Override
    public void enterDashes(DialogChatbotParser.DashesContext ctx) {
        dashCount = ctx.getText().length();
    }

    @Override
    public void exitResponseDefined(DialogChatbotParser.ResponseDefinedContext ctx) {

        List<String> keywords = new ArrayList<>(keywordList);
        keywordList.clear();

        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(responseString,actionType),keywords);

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

        TriggerResponseMapper triggerResponseMapper = new TriggerResponseMapper(new Response(null,ActionType.QUIT),keywordList);
        dialogChatbot.addTrigger(triggerResponseMapper);
        keywordList.clear();
    }

    @Override
    public void exitKeyword(DialogChatbotParser.KeywordContext ctx) {
        keywordList.add(ctx.STRING().getText().trim());
    }

}