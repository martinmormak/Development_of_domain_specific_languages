// Generated from C:/Users/juraj/Documents/SCHOOL/TUKE_2024_2025_ZS/VD-ŠJ/Code/vd-sj/ChatBot-Generator/src/main/antlr/DialogChatbot.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link DialogChatbotParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface DialogChatbotVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#chatbot}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitChatbot(DialogChatbotParser.ChatbotContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ResponseDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResponseDefined(DialogChatbotParser.ResponseDefinedContext ctx);
	/**
	 * Visit a parse tree produced by the {@code QuitDefined}
	 * labeled alternative in {@link DialogChatbotParser#triggerResponseMapper}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitQuitDefined(DialogChatbotParser.QuitDefinedContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#keyword}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyword(DialogChatbotParser.KeywordContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#response}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitResponse(DialogChatbotParser.ResponseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitName(DialogChatbotParser.NameContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#intro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntro(DialogChatbotParser.IntroContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#outro}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutro(DialogChatbotParser.OutroContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#noResponse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNoResponse(DialogChatbotParser.NoResponseContext ctx);
	/**
	 * Visit a parse tree produced by {@link DialogChatbotParser#dashes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDashes(DialogChatbotParser.DashesContext ctx);
}