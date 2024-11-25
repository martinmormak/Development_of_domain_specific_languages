// Generated from C:/Vlado/Skola/4. rocnik/ZS/VD-SJ/Projekt/vd-sj/ChatBot-Generator/src/main/antlr/DialogChatbot.g4 by ANTLR 4.13.1
package antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class DialogChatbotParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, NL=12, STRING=13, WS=14;
	public static final int
		RULE_chatbot = 0, RULE_triggerResponseMapper = 1, RULE_keyword = 2, RULE_response = 3, 
		RULE_actionType = 4, RULE_name = 5, RULE_intro = 6, RULE_outro = 7, RULE_noResponse = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"chatbot", "triggerResponseMapper", "keyword", "response", "actionType", 
			"name", "intro", "outro", "noResponse"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'-'", "'|'", "'->'", "'<'", "'>'", "'.'", "'?'", "'name'", "'intro'", 
			"'outro'", "'noResponse'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			"NL", "STRING", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "DialogChatbot.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DialogChatbotParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ChatbotContext extends ParserRuleContext {
		public NameContext name() {
			return getRuleContext(NameContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(DialogChatbotParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(DialogChatbotParser.NL, i);
		}
		public IntroContext intro() {
			return getRuleContext(IntroContext.class,0);
		}
		public OutroContext outro() {
			return getRuleContext(OutroContext.class,0);
		}
		public NoResponseContext noResponse() {
			return getRuleContext(NoResponseContext.class,0);
		}
		public List<TriggerResponseMapperContext> triggerResponseMapper() {
			return getRuleContexts(TriggerResponseMapperContext.class);
		}
		public TriggerResponseMapperContext triggerResponseMapper(int i) {
			return getRuleContext(TriggerResponseMapperContext.class,i);
		}
		public ChatbotContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_chatbot; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterChatbot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitChatbot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitChatbot(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ChatbotContext chatbot() throws RecognitionException {
		ChatbotContext _localctx = new ChatbotContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_chatbot);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(18);
			name();
			setState(19);
			match(NL);
			setState(20);
			intro();
			setState(21);
			match(NL);
			setState(22);
			outro();
			setState(23);
			match(NL);
			setState(24);
			noResponse();
			setState(25);
			match(NL);
			setState(26);
			triggerResponseMapper();
			setState(31);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(27);
				match(NL);
				setState(28);
				triggerResponseMapper();
				}
				}
				setState(33);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TriggerResponseMapperContext extends ParserRuleContext {
		public TriggerResponseMapperContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_triggerResponseMapper; }
	 
		public TriggerResponseMapperContext() { }
		public void copyFrom(TriggerResponseMapperContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ResponseDefinedContext extends TriggerResponseMapperContext {
		public List<KeywordContext> keyword() {
			return getRuleContexts(KeywordContext.class);
		}
		public KeywordContext keyword(int i) {
			return getRuleContext(KeywordContext.class,i);
		}
		public ResponseContext response() {
			return getRuleContext(ResponseContext.class,0);
		}
		public ResponseDefinedContext(TriggerResponseMapperContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterResponseDefined(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitResponseDefined(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitResponseDefined(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class QuitDefinedContext extends TriggerResponseMapperContext {
		public List<KeywordContext> keyword() {
			return getRuleContexts(KeywordContext.class);
		}
		public KeywordContext keyword(int i) {
			return getRuleContext(KeywordContext.class,i);
		}
		public QuitDefinedContext(TriggerResponseMapperContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterQuitDefined(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitQuitDefined(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitQuitDefined(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TriggerResponseMapperContext triggerResponseMapper() throws RecognitionException {
		TriggerResponseMapperContext _localctx = new TriggerResponseMapperContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_triggerResponseMapper);
		int _la;
		try {
			setState(62);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__0:
			case STRING:
				_localctx = new ResponseDefinedContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(37);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__0) {
					{
					{
					setState(34);
					match(T__0);
					}
					}
					setState(39);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(40);
				keyword();
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__1) {
					{
					{
					setState(41);
					match(T__1);
					setState(42);
					keyword();
					}
					}
					setState(47);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(48);
				match(T__2);
				setState(49);
				response();
				}
				break;
			case T__3:
				_localctx = new QuitDefinedContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(51);
				match(T__3);
				setState(52);
				keyword();
				setState(57);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__1) {
					{
					{
					setState(53);
					match(T__1);
					setState(54);
					keyword();
					}
					}
					setState(59);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(60);
				match(T__4);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class KeywordContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public KeywordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_keyword; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterKeyword(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitKeyword(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitKeyword(this);
			else return visitor.visitChildren(this);
		}
	}

	public final KeywordContext keyword() throws RecognitionException {
		KeywordContext _localctx = new KeywordContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_keyword);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(64);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ResponseContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public ActionTypeContext actionType() {
			return getRuleContext(ActionTypeContext.class,0);
		}
		public ResponseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_response; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterResponse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitResponse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitResponse(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ResponseContext response() throws RecognitionException {
		ResponseContext _localctx = new ResponseContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_response);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(66);
			match(STRING);
			setState(67);
			actionType();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActionTypeContext extends ParserRuleContext {
		public ActionTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actionType; }
	 
		public ActionTypeContext() { }
		public void copyFrom(ActionTypeContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ActionTypeContext {
		public StatementContext(ActionTypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class QuestionContext extends ActionTypeContext {
		public QuestionContext(ActionTypeContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterQuestion(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitQuestion(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitQuestion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActionTypeContext actionType() throws RecognitionException {
		ActionTypeContext _localctx = new ActionTypeContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_actionType);
		int _la;
		try {
			setState(73);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case EOF:
			case T__5:
			case NL:
				_localctx = new StatementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(70);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__5) {
					{
					setState(69);
					match(T__5);
					}
				}

				}
				break;
			case T__6:
				_localctx = new QuestionContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(72);
				match(T__6);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NameContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public NameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_name; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NameContext name() throws RecognitionException {
		NameContext _localctx = new NameContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_name);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			match(T__7);
			setState(76);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IntroContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public IntroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_intro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterIntro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitIntro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitIntro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IntroContext intro() throws RecognitionException {
		IntroContext _localctx = new IntroContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_intro);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			match(T__8);
			setState(79);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OutroContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public OutroContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_outro; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterOutro(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitOutro(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitOutro(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OutroContext outro() throws RecognitionException {
		OutroContext _localctx = new OutroContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_outro);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			match(T__9);
			setState(82);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NoResponseContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(DialogChatbotParser.STRING, 0); }
		public NoResponseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_noResponse; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).enterNoResponse(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DialogChatbotListener ) ((DialogChatbotListener)listener).exitNoResponse(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DialogChatbotVisitor ) return ((DialogChatbotVisitor<? extends T>)visitor).visitNoResponse(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NoResponseContext noResponse() throws RecognitionException {
		NoResponseContext _localctx = new NoResponseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_noResponse);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			match(T__10);
			setState(85);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u000eX\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0005\u0000\u001e\b\u0000\n\u0000\f\u0000!\t\u0000\u0001\u0001\u0005"+
		"\u0001$\b\u0001\n\u0001\f\u0001\'\t\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001,\b\u0001\n\u0001\f\u0001/\t\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005"+
		"\u00018\b\u0001\n\u0001\f\u0001;\t\u0001\u0001\u0001\u0001\u0001\u0003"+
		"\u0001?\b\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0003\u0004G\b\u0004\u0001\u0004\u0003\u0004J\b\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0000"+
		"\u0000\t\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0000\u0000U\u0000"+
		"\u0012\u0001\u0000\u0000\u0000\u0002>\u0001\u0000\u0000\u0000\u0004@\u0001"+
		"\u0000\u0000\u0000\u0006B\u0001\u0000\u0000\u0000\bI\u0001\u0000\u0000"+
		"\u0000\nK\u0001\u0000\u0000\u0000\fN\u0001\u0000\u0000\u0000\u000eQ\u0001"+
		"\u0000\u0000\u0000\u0010T\u0001\u0000\u0000\u0000\u0012\u0013\u0003\n"+
		"\u0005\u0000\u0013\u0014\u0005\f\u0000\u0000\u0014\u0015\u0003\f\u0006"+
		"\u0000\u0015\u0016\u0005\f\u0000\u0000\u0016\u0017\u0003\u000e\u0007\u0000"+
		"\u0017\u0018\u0005\f\u0000\u0000\u0018\u0019\u0003\u0010\b\u0000\u0019"+
		"\u001a\u0005\f\u0000\u0000\u001a\u001f\u0003\u0002\u0001\u0000\u001b\u001c"+
		"\u0005\f\u0000\u0000\u001c\u001e\u0003\u0002\u0001\u0000\u001d\u001b\u0001"+
		"\u0000\u0000\u0000\u001e!\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000"+
		"\u0000\u0000\u001f \u0001\u0000\u0000\u0000 \u0001\u0001\u0000\u0000\u0000"+
		"!\u001f\u0001\u0000\u0000\u0000\"$\u0005\u0001\u0000\u0000#\"\u0001\u0000"+
		"\u0000\u0000$\'\u0001\u0000\u0000\u0000%#\u0001\u0000\u0000\u0000%&\u0001"+
		"\u0000\u0000\u0000&(\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000"+
		"(-\u0003\u0004\u0002\u0000)*\u0005\u0002\u0000\u0000*,\u0003\u0004\u0002"+
		"\u0000+)\u0001\u0000\u0000\u0000,/\u0001\u0000\u0000\u0000-+\u0001\u0000"+
		"\u0000\u0000-.\u0001\u0000\u0000\u0000.0\u0001\u0000\u0000\u0000/-\u0001"+
		"\u0000\u0000\u000001\u0005\u0003\u0000\u000012\u0003\u0006\u0003\u0000"+
		"2?\u0001\u0000\u0000\u000034\u0005\u0004\u0000\u000049\u0003\u0004\u0002"+
		"\u000056\u0005\u0002\u0000\u000068\u0003\u0004\u0002\u000075\u0001\u0000"+
		"\u0000\u00008;\u0001\u0000\u0000\u000097\u0001\u0000\u0000\u00009:\u0001"+
		"\u0000\u0000\u0000:<\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000\u0000"+
		"<=\u0005\u0005\u0000\u0000=?\u0001\u0000\u0000\u0000>%\u0001\u0000\u0000"+
		"\u0000>3\u0001\u0000\u0000\u0000?\u0003\u0001\u0000\u0000\u0000@A\u0005"+
		"\r\u0000\u0000A\u0005\u0001\u0000\u0000\u0000BC\u0005\r\u0000\u0000CD"+
		"\u0003\b\u0004\u0000D\u0007\u0001\u0000\u0000\u0000EG\u0005\u0006\u0000"+
		"\u0000FE\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GJ\u0001\u0000"+
		"\u0000\u0000HJ\u0005\u0007\u0000\u0000IF\u0001\u0000\u0000\u0000IH\u0001"+
		"\u0000\u0000\u0000J\t\u0001\u0000\u0000\u0000KL\u0005\b\u0000\u0000LM"+
		"\u0005\r\u0000\u0000M\u000b\u0001\u0000\u0000\u0000NO\u0005\t\u0000\u0000"+
		"OP\u0005\r\u0000\u0000P\r\u0001\u0000\u0000\u0000QR\u0005\n\u0000\u0000"+
		"RS\u0005\r\u0000\u0000S\u000f\u0001\u0000\u0000\u0000TU\u0005\u000b\u0000"+
		"\u0000UV\u0005\r\u0000\u0000V\u0011\u0001\u0000\u0000\u0000\u0007\u001f"+
		"%-9>FI";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}