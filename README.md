# Doménovo špecifický jazyk pre dialógového chatbota

## Abstraktná syntax

Doménový model jazyka je vyjadrený pomocou nižšie uvedeného UML diagramu tried.

![DSL UML diagram tried](diagram.png)

Formálna definícia jazyka pomocou BNF:
```
    Chatbot -> Name Intro Outro Trigger+
    Trigger -> Keyword+ Trigger* Response
    Keyword -> string
    Response -> string ActionType
    ActionType -> string
    Name -> string
    Intro -> string
    Outro -> string 
```

**Definovanie chatbota:** Dialógový chatbot (DialogChatbot) má nadefinované rôzne kombinácie slov/triggery (Trigger), ktoré porovnáva so vstupom od používateľa. K týmto kombináciam sú priradené odpovede (Response). Každá odpoveď má svoj typ (ActionType), ktorý opisuje reakciu chatbota na danú kombináciu slov.

**Konverzácia s chatbotom:** Konverzácia začína úvodnou hláškou/pozdravom od chatbota. Používateľ posiela správy, na ktoré chatbot reaguje odpoveďou alebou akciou.

## Validácia

Overenie správnosti jazyka je implementované v každej triede v priečinku `builder`. Triedy overujú nasledovné podmienky:
- k vytvorenému triggeru bola vytvorená aj odpoveď
- jazyk obsahuje trigger na ukončenie chatbota
- správnosť hĺbky triggerov


## Konkrétna syntax

Na implementáciu konkrétnej syntaxe bola ako hostiteľský jazyk použitá Java.

### Interný doménovo-špecifický jazyk

Konkrétna syntax bola implementovaná podľa niekolkých vzorov.

|        Vzor       |    Trieda    |   Ukážka   | 
| :---------------- | :----------- | :--------- | 
| Function Sequence | [FunctionSequenceBuilder](ChatBot-Generator/src/main/java/org/builder/functionsequence/FunctionSequenceBuilder.java)|[MainFunctionSequence](ChatBot-Generator/src/main/java/org/main/MainFunctionSequence.java)|
| Method Chaining | [MethodChainingBuilder](ChatBot-Generator/src/main/java/org/builder/methodchaining/MethodChainingBuilder.java)|[MainMethodChaining](ChatBot-Generator/src/main/java/org/main/MainMethodChaining.java)|
| Nested Functions | [NestedFunctionsBuilder](ChatBot-Generator/src/main/java/org/builder/nestedfunctions/NestedFunctionsBuilder.java)|[MainNestedFunctions](ChatBot-Generator/src/main/java/org/main/MainNestedFunctions.java)|

Projekt obsahuje aj triedu [Converter](ChatBot-Generator/src/main/java/org/builder/txtConverter/Converter.java), ktorá pracuváva vetu napísanú v textovom súbore [domain_specific_language.txt](ChatBot-Generator/templates/domain_specific_language.txt) (ukážka: [MainConverter](ChatBot-Generator/src/main/java/org/main/MainConverter.java)). 


## Sémantika

