package antlr;

import org.core.DialogChatbot;

public class DialogChatbotCustomListener extends DialogChatbotBaseListener {
    private DialogChatbot dialogChatbot;

    @Override
    public void exitName(DialogChatbotParser.NameContext ctx) {
        dialogChatbot = new DialogChatbot(ctx.STRING().getText());
        System.out.println(ctx.STRING().getText());
    }

    @Override
    public void exitIntro(DialogChatbotParser.IntroContext ctx) {
        dialogChatbot.setWelcomeMessage(ctx.STRING().getText());
    }

    @Override
    public void exitOutro(DialogChatbotParser.OutroContext ctx) {
        super.exitOutro(ctx);
    }

    @Override
    public void exitNoResponse(DialogChatbotParser.NoResponseContext ctx) {
        super.exitNoResponse(ctx);
    }
}
