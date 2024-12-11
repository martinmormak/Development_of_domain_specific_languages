<?xml version="1.0" encoding="UTF-8"?>
<model ref="r:fe5bfcc1-f47d-4eec-b997-72d5e7a30077(ChatBotLanguage.sandbox)">
  <persistence version="9" />
  <languages>
    <use id="dcf2b804-ec4b-4fdf-a458-04d2e89808c0" name="ChatBotLanguage" version="0" />
  </languages>
  <imports />
  <registry>
    <language id="ceab5195-25ea-4f22-9b92-103b95ca8c0c" name="jetbrains.mps.lang.core">
      <concept id="1169194658468" name="jetbrains.mps.lang.core.structure.INamedConcept" flags="ngI" index="TrEIO">
        <property id="1169194664001" name="name" index="TrG5h" />
      </concept>
    </language>
    <language id="dcf2b804-ec4b-4fdf-a458-04d2e89808c0" name="ChatBotLanguage">
      <concept id="441613504646800302" name="ChatBotLanguage.structure.TriggerResponseMapper" flags="ng" index="2en0Ua">
        <child id="441613504646800318" name="response" index="2en0Uq" />
        <child id="441613504646800319" name="triggerResponseMapper" index="2en0Ur" />
        <child id="441613504646800334" name="keyWords" index="2en0VE" />
      </concept>
      <concept id="441613504646800296" name="ChatBotLanguage.structure.DialogChatbot" flags="ng" index="2en0Uc">
        <property id="441613504646800300" name="NoRepsonseMessage" index="2en0U8" />
        <property id="441613504646800298" name="WecomeMessage" index="2en0Ue" />
        <property id="441613504646800299" name="GoodbyeMessage" index="2en0Uf" />
        <child id="441613504646800301" name="triggerResponseMapers" index="2en0U9" />
      </concept>
      <concept id="441613504646800336" name="ChatBotLanguage.structure.KeyWord" flags="ng" index="2en0VO">
        <property id="441613504646800337" name="keyWord" index="2en0VP" />
      </concept>
      <concept id="441613504646813496" name="ChatBotLanguage.structure.Quit" flags="ng" index="2envCs" />
      <concept id="441613504646813497" name="ChatBotLanguage.structure.Respond" flags="ng" index="2envCt">
        <property id="441613504646813500" name="response" index="2envCo" />
      </concept>
    </language>
  </registry>
  <node concept="2en0Uc" id="5JVhFeLBlSO">
    <property role="TrG5h" value="Name" />
    <property role="2en0Ue" value="Hello and welcome to this chatBot" />
    <property role="2en0Uf" value="Goodbye" />
    <property role="2en0U8" value="Cannot responed to this message" />
    <node concept="2en0Ua" id="5JVhFeLBULs" role="2en0U9">
      <node concept="2en0VO" id="5JVhFeLBULt" role="2en0VE">
        <property role="2en0VP" value="slovicko" />
      </node>
      <node concept="2en0Ua" id="5JVhFeLC2as" role="2en0Ur">
        <node concept="2en0VO" id="5JVhFeLC2at" role="2en0VE">
          <property role="2en0VP" value="word" />
        </node>
        <node concept="2envCt" id="5JVhFeLC2av" role="2en0Uq">
          <property role="2envCo" value="pes" />
        </node>
      </node>
      <node concept="2envCt" id="5JVhFeLC2a$" role="2en0Uq">
        <property role="2envCo" value="pes1" />
      </node>
    </node>
    <node concept="2en0Ua" id="5JVhFeLC2aA" role="2en0U9">
      <node concept="2en0VO" id="5JVhFeLC2aB" role="2en0VE">
        <property role="2en0VP" value="quit" />
      </node>
      <node concept="2envCs" id="5JVhFeLC9Ns" role="2en0Uq" />
    </node>
  </node>
</model>

