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

        TriggerResponseMapper trm = triggerResponseMapperList.get(triggerResponseMapperList.size() - 1);
        for (int lvl = 0; lvl < dashCount - 1; lvl++) {
                List<TriggerResponseMapper> trmList = trm.getTriggerResponseMapperList();
                trm = trmList.get(trmList.size() - 1);
        }
        trm.getTriggerResponseMapperList().add(triggerResponseMapper);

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