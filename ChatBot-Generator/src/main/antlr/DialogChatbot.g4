grammar DialogChatbot;

Chatbot: Name Intro Outro NoResponse TriggerResponseMapper+;
TriggerResponseMapper: Keyword+ TriggerResponseMapper* Response;
Keyword: STRING;
Response: STRING ActionType;
ActionType: STRING;
Name: 'name' STRING;
Intro: 'intro' STRING;
Outro: 'outro' STRING;
NoResponse: 'noResponse' STRING;

STRING: [a-zA-Z0-9]~[\n]*;
WS : [ \t\r\n]+ -> skip;

