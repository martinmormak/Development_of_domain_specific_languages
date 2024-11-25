grammar DialogChatbot;

chatbot: name NL intro NL outro NL noResponse NL triggerResponseMapper+ NL;
triggerResponseMapper:
    '-'* keyword ('|' keyword)* '->' response NL (triggerResponseMapper)* #ResponseDefined
    | '<' keyword ('|' keyword)* '>' #QuitDefined
    ;
keyword: STRING;
response: STRING actionType;
actionType:
    '.'?    #Statement
    | '?'   #Question
    ;
name: 'name' STRING;
intro: 'intro' STRING;
outro: 'outro' STRING;
noResponse: 'noResponse' STRING;

NL: '\r'? '\n';
STRING: [a-zA-Z0-9:]~[\n]*;
WS : [ \t\r\n]+ -> skip;

