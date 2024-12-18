grammar DialogChatbot;

chatbot: name NL+ intro NL+ outro NL+ noResponse NL+ triggerResponseMapper (NL+ triggerResponseMapper)*;

triggerResponseMapper:
    dashes keyword ('|' keyword)* '->' response #ResponseDefined
    | '<' keyword ('|' keyword)* '>' #QuitDefined
    ;

keyword: STRING;
response: STRING;

name: '"name"' STRING;
intro: '"intro"' STRING;
outro: '"outro"' STRING;
noResponse: '"noResponse"' STRING;

dashes: '-'*;

STRING: [a-zA-Z0-9 .?!°':)’,áäéóíýúôňščťďžľĺ]+;
NL: '\r'? '\n';
WS : [ \t\r]+ -> skip;