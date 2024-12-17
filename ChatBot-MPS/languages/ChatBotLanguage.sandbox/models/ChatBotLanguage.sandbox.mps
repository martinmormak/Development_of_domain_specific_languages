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
        <child id="2776764095854786556" name="quit" index="2gWFJ7" />
      </concept>
      <concept id="441613504646800336" name="ChatBotLanguage.structure.KeyWord" flags="ng" index="2en0VO">
        <property id="441613504646800337" name="keyWord" index="2en0VP" />
      </concept>
      <concept id="441613504646813503" name="ChatBotLanguage.structure.Question" flags="ng" index="2envCr">
        <property id="441613504646813504" name="response" index="2envD$" />
      </concept>
      <concept id="441613504646813496" name="ChatBotLanguage.structure.Quit" flags="ng" index="2envCs">
        <child id="2776764095854786559" name="keyWords" index="2gWFJ4" />
      </concept>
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
    <node concept="2en0Ua" id="18SS9O7diWN" role="2en0U9">
      <node concept="2en0Ua" id="18SS9O7diWZ" role="2en0Ur">
        <node concept="2en0Ua" id="2IUuwqLsiUq" role="2en0Ur">
          <node concept="2en0VO" id="2IUuwqLsiUr" role="2en0VE">
            <property role="2en0VP" value="my" />
          </node>
          <node concept="2en0VO" id="2IUuwqLsiUt" role="2en0VE">
            <property role="2en0VP" value="god" />
          </node>
          <node concept="2envCr" id="2IUuwqLsiUx" role="2en0Uq">
            <property role="2envD$" value="do you need help also" />
          </node>
        </node>
        <node concept="2en0VO" id="18SS9O7diX0" role="2en0VE">
          <property role="2en0VP" value="quit" />
        </node>
        <node concept="2en0VO" id="18SS9O7diX4" role="2en0VE">
          <property role="2en0VP" value="end" />
        </node>
        <node concept="2en0VO" id="18SS9O7diX5" role="2en0VE">
          <property role="2en0VP" value="odid" />
        </node>
        <node concept="2envCt" id="6GrBbmj64Fi" role="2en0Uq">
          <property role="2envCo" value="quit" />
        </node>
      </node>
      <node concept="2en0Ua" id="6GrBbmj7fEP" role="2en0Ur">
        <node concept="2en0Ua" id="6GrBbmj7fEX" role="2en0Ur">
          <node concept="2en0VO" id="6GrBbmj7fEY" role="2en0VE">
            <property role="2en0VP" value="ina" />
          </node>
          <node concept="2envCt" id="6GrBbmj7fF0" role="2en0Uq">
            <property role="2envCo" value="a toto je uz ina uroven" />
          </node>
          <node concept="2en0Ua" id="2IUuwqLsiUD" role="2en0Ur">
            <node concept="2en0VO" id="2IUuwqLsiUE" role="2en0VE">
              <property role="2en0VP" value="more" />
            </node>
            <node concept="2en0VO" id="2IUuwqLsiUG" role="2en0VE">
              <property role="2en0VP" value="gimme" />
            </node>
            <node concept="2en0VO" id="2IUuwqLsiUH" role="2en0VE">
              <property role="2en0VP" value="even" />
            </node>
            <node concept="2envCt" id="2IUuwqLsiUJ" role="2en0Uq">
              <property role="2envCo" value="hello there" />
            </node>
          </node>
        </node>
        <node concept="2en0VO" id="6GrBbmj7fEQ" role="2en0VE">
          <property role="2en0VP" value="ta ista uroven" />
        </node>
        <node concept="2envCr" id="6GrBbmj7fES" role="2en0Uq">
          <property role="2envD$" value="som na rovnakej urovni" />
        </node>
      </node>
      <node concept="2en0VO" id="18SS9O7diWO" role="2en0VE">
        <property role="2en0VP" value="ahoj" />
      </node>
      <node concept="2en0VO" id="18SS9O7diWQ" role="2en0VE">
        <property role="2en0VP" value="ja" />
      </node>
      <node concept="2en0VO" id="18SS9O7diWR" role="2en0VE">
        <property role="2en0VP" value="sa" />
      </node>
      <node concept="2en0VO" id="18SS9O7diWS" role="2en0VE">
        <property role="2en0VP" value="volam" />
      </node>
      <node concept="2envCt" id="18SS9O7diWU" role="2en0Uq">
        <property role="2envCo" value="peter" />
      </node>
    </node>
    <node concept="2envCs" id="6GrBbmj6gQs" role="2gWFJ7">
      <node concept="2en0VO" id="2IUuwqLswwl" role="2gWFJ4">
        <property role="2en0VP" value="quit" />
      </node>
      <node concept="2en0VO" id="2IUuwqLswwm" role="2gWFJ4">
        <property role="2en0VP" value="end" />
      </node>
      <node concept="2en0VO" id="2IUuwqLswwn" role="2gWFJ4">
        <property role="2en0VP" value="konec" />
      </node>
    </node>
  </node>
</model>

