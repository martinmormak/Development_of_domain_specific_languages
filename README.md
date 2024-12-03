# Doménovo špecifický jazyk pre dialógového chatbota

## Abstraktná syntax

Doménový model jazyka je vyjadrený pomocou nižšie uvedeného UML diagramu tried.

![DSL UML diagram tried](diagram.png)

Formálna definícia jazyka pomocou EBNF:
```
    Chatbot -> Name Intro Outro noResponse TriggerResponseMapper+
    TriggerResponseMapper -> Keyword+ TriggerResponseMapper* Response
    Keyword -> string
    Response -> string ActionType
    ActionType -> string
    Name -> string
    Intro -> string
    Outro -> string 
    noResponse -> string
```

**Definovanie chatbota:** Dialógový chatbot [DialogChatbot](ChatBot-Generator/src/main/java/org/core/DialogChatbot.java) má nadefinované rôzne kombinácie kľúčových slov [TriggerResponseMapper](ChatBot-Generator/src/main/java/org/core/TriggerResponseMapper.java), ktoré porovnáva so vstupom od používateľa. K týmto kombináciám sú priradené odpovede [Response](ChatBot-Generator/src/main/java/org/core/Response.java). Každá odpoveď má svoj typ [ActionType](ChatBot-Generator/src/main/java/org/core/ActionType.java), ktorý opisuje reakciu chatbota na danú kombináciu slov.

**Konverzácia s chatbotom:** Konverzácia začína úvodnou hláškou/pozdravom od chatbota. Používateľ posiela správy, na ktoré chatbot reaguje príslušnou akciou.

## Validácia

Validácia je súčasťou tried modelu jazyka - metóda **validate()** zahŕňa overenie:
 - Prázdne a `null` reťazce
 - Prázdny zoznam kľúčových slov
 - Prázdny zoznam objektov mapujúcich kľúčové slová a odpovede
 - Existenciu odpovede pre každý zoznam kľúčových slovo
 - Možnosť ukončenia konverzácie s chatbotom


## Konkrétna syntax

### Interný doménovo-špecifický jazyk

Na implementáciu interného DSL bola ako hostiteľský jazyk použitá Java. Implementácia bola urobená podľa niekoľkých vzorov.

|        Vzor       |    Trieda    |   Ukážka   | 
| :---------------- | :----------- | :--------- | 
| Function Sequence | [FunctionSequenceBuilder](ChatBot-Generator/src/main/java/org/builder/functionsequence/FunctionSequenceBuilder.java)|[MainFunctionSequence](ChatBot-Generator/src/main/java/org/main/MainFunctionSequence.java)|
| Method Chaining | [MethodChainingBuilder](ChatBot-Generator/src/main/java/org/builder/methodchaining/MethodChainingBuilder.java)|[MainMethodChaining](ChatBot-Generator/src/main/java/org/main/MainMethodChaining.java)|
| Nested Functions | [NestedFunctionsBuilder](ChatBot-Generator/src/main/java/org/builder/nestedfunctions/NestedFunctionsBuilder.java)|[MainNestedFunctions](ChatBot-Generator/src/main/java/org/main/MainNestedFunctions.java)|

Projekt obsahuje aj triedu [Converter](ChatBot-Generator/src/main/java/org/builder/txtConverter/Converter.java), ktorá spracuváva vetu napísanú v textovom súbore [domain_specific_language.txt](ChatBot-Generator/templates/domain_specific_language.txt) (ukážka: [MainConverter](ChatBot-Generator/src/main/java/org/main/MainConverter.java)). 

### Externý doménovo-špecifický jazyk
Konkrétna sytax je definovaná prostredníctvom gramatiky [DialogChatbot.g4](ChatBot-Generator/src/main/antlr/DialogChatbot.g4) pre nástroj ANTLR 4. <br>
Strom odvodenia je spracovaný podľa vzoru Listener, trieda [DialogChatbotCustomListener](ChatBot-Generator/src/main/java/antlr/DialogChatbotCustomListener.java).<br>
Balík: [antlr](ChatBot-Generator/src/main/java/antlr)<br>
Ukážkové vety z jazyka:<br>
 - [WeatherBot](ChatBot-Generator/templates/weather_report.txt)
 - [Chatbot](ChatBot-Generator/templates/domain_specific_language.txt)
 - [CookingBot](ChatBot-Generator/templates/cooking_bot.txt)


## Sémantika

Sémantika je definovaná pomocou:

- Interpretátora - trieda [DialogChatbot](ChatBot-Generator/src/main/java/org/core/DialogChatbot.java)

Balík: [sk.tuke.dsl.gamelang.semantics](ChatBot-Generator/src/main/java/org/core)