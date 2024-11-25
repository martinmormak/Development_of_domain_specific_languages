// Generated from C:/Vlado/Skola/4. rocnik/ZS/VD-SJ/Projekt/vd-sj/ChatBot-Generator/src/main/antlr/DialogChatbot.g4 by ANTLR 4.13.1
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DialogChatbotParser}.
 */
public interface DialogChatbotListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#chatbot}.
	 * @param ctx the parse tree
	 */
	void enterChatbot(DialogChatbotParser.ChatbotContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#chatbot}.
	 * @param ctx the parse tree
	 */
	void exitChatbot(DialogChatbotParser.ChatbotContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ResponseDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 */
	void enterResponseDefined(DialogChatbotParser.ResponseDefinedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ResponseDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 */
	void exitResponseDefined(DialogChatbotParser.ResponseDefinedContext ctx);
	/**
	 * Enter a parse tree produced by the {@code QuitDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 */
	void enterQuitDefined(DialogChatbotParser.QuitDefinedContext ctx);
	/**
	 * Exit a parse tree produced by the {@code QuitDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 */
	void exitQuitDefined(DialogChatbotParser.QuitDefinedContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#keyword}.
	 * @param ctx the parse tree
	 */
	void enterKeyword(DialogChatbotParser.KeywordContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#keyword}.
	 * @param ctx the parse tree
	 */
	void exitKeyword(DialogChatbotParser.KeywordContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#response}.
	 * @param ctx the parse tree
	 */
	void enterResponse(DialogChatbotParser.ResponseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#response}.
	 * @param ctx the parse tree
	 */
	void exitResponse(DialogChatbotParser.ResponseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Statement}
	 * labeled alternative in {@link DialogChatbotParser#actionType}.
	 * @param ctx the parse tree
	 */
	void enterStatement(DialogChatbotParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Statement}
	 * labeled alternative in {@link DialogChatbotParser#actionType}.
	 * @param ctx the parse tree
	 */
	void exitStatement(DialogChatbotParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Question}
	 * labeled alternative in {@link DialogChatbotParser#actionType}.
	 * @param ctx the parse tree
	 */
	void enterQuestion(DialogChatbotParser.QuestionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Question}
	 * labeled alternative in {@link DialogChatbotParser#actionType}.
	 * @param ctx the parse tree
	 */
	void exitQuestion(DialogChatbotParser.QuestionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#name}.
	 * @param ctx the parse tree
	 */
	void enterName(DialogChatbotParser.NameContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#name}.
	 * @param ctx the parse tree
	 */
	void exitName(DialogChatbotParser.NameContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#intro}.
	 * @param ctx the parse tree
	 */
	void enterIntro(DialogChatbotParser.IntroContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#intro}.
	 * @param ctx the parse tree
	 */
	void exitIntro(DialogChatbotParser.IntroContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#outro}.
	 * @param ctx the parse tree
	 */
	void enterOutro(DialogChatbotParser.OutroContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#outro}.
	 * @param ctx the parse tree
	 */
	void exitOutro(DialogChatbotParser.OutroContext ctx);
	/**
	 * Enter a parse tree produced by {@link DialogChatbotParser#noResponse}.
	 * @param ctx the parse tree
	 */
	void enterNoResponse(DialogChatbotParser.NoResponseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DialogChatbotParser#noResponse}.
	 * @param ctx the parse tree
	 */
	void exitNoResponse(DialogChatbotParser.NoResponseContext ctx);
}