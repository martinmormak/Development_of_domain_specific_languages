<?xml version="1.0" encoding="UTF-8"?>
<model ref="r:5eec71f1-fad3-43de-896e-1f7309fec7db(ChatBotLanguage.structure)">
  <persistence version="9" />
  <languages>
    <devkit ref="78434eb8-b0e5-444b-850d-e7c4ad2da9ab(jetbrains.mps.devkit.aspect.structure)" />
  </languages>
  <imports>
    <import index="tpck" ref="r:00000000-0000-4000-0000-011c89590288(jetbrains.mps.lang.core.structure)" implicit="true" />
  </imports>
  <registry>
    <language id="c72da2b9-7cce-4447-8389-f407dc1158b7" name="jetbrains.mps.lang.structure">
      <concept id="1169125787135" name="jetbrains.mps.lang.structure.structure.AbstractConceptDeclaration" flags="ig" index="PkWjJ">
        <property id="6714410169261853888" name="conceptId" index="EcuMT" />
        <property id="4628067390765956802" name="abstract" index="R5$K7" />
        <child id="1071489727083" name="linkDeclaration" index="1TKVEi" />
        <child id="1071489727084" name="propertyDeclaration" index="1TKVEl" />
      </concept>
      <concept id="1169127622168" name="jetbrains.mps.lang.structure.structure.InterfaceConceptReference" flags="ig" index="PrWs8">
        <reference id="1169127628841" name="intfc" index="PrY4T" />
      </concept>
      <concept id="1071489090640" name="jetbrains.mps.lang.structure.structure.ConceptDeclaration" flags="ig" index="1TIwiD">
        <property id="1096454100552" name="rootable" index="19KtqR" />
        <reference id="1071489389519" name="extends" index="1TJDcQ" />
        <child id="1169129564478" name="implements" index="PzmwI" />
      </concept>
      <concept id="1071489288299" name="jetbrains.mps.lang.structure.structure.PropertyDeclaration" flags="ig" index="1TJgyi">
        <property id="241647608299431129" name="propertyId" index="IQ2nx" />
        <reference id="1082985295845" name="dataType" index="AX2Wp" />
      </concept>
      <concept id="1071489288298" name="jetbrains.mps.lang.structure.structure.LinkDeclaration" flags="ig" index="1TJgyj">
        <property id="1071599776563" name="role" index="20kJfa" />
        <property id="1071599893252" name="sourceCardinality" index="20lbJX" />
        <property id="1071599937831" name="metaClass" index="20lmBu" />
        <property id="241647608299431140" name="linkId" index="IQ2ns" />
        <reference id="1071599976176" name="target" index="20lvS9" />
      </concept>
    </language>
    <language id="ceab5195-25ea-4f22-9b92-103b95ca8c0c" name="jetbrains.mps.lang.core">
      <concept id="1169194658468" name="jetbrains.mps.lang.core.structure.INamedConcept" flags="ngI" index="TrEIO">
        <property id="1169194664001" name="name" index="TrG5h" />
      </concept>
    </language>
  </registry>
  <node concept="1TIwiD" id="owVii8veeC">
    <property role="EcuMT" value="441613504646800296" />
    <property role="TrG5h" value="DialogChatbot" />
    <property role="19KtqR" value="true" />
    <ref role="1TJDcQ" to="tpck:gw2VY9q" />
    <node concept="1TJgyi" id="owVii8veeE" role="1TKVEl">
      <property role="IQ2nx" value="441613504646800298" />
      <property role="TrG5h" value="WecomeMessage" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
    <node concept="1TJgyi" id="owVii8veeF" role="1TKVEl">
      <property role="IQ2nx" value="441613504646800299" />
      <property role="TrG5h" value="GoodbyeMessage" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
    <node concept="1TJgyi" id="owVii8veeG" role="1TKVEl">
      <property role="IQ2nx" value="441613504646800300" />
      <property role="TrG5h" value="NoRepsonseMessage" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
    <node concept="1TJgyj" id="owVii8veeH" role="1TKVEi">
      <property role="IQ2ns" value="441613504646800301" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="triggerResponseMapers" />
      <property role="20lbJX" value="fLJekj6/_1__n" />
      <ref role="20lvS9" node="owVii8veeI" resolve="TriggerResponseMapper" />
    </node>
    <node concept="1TJgyj" id="2q933IQuVvW" role="1TKVEi">
      <property role="IQ2ns" value="2776764095854786556" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="quit" />
      <property role="20lbJX" value="fLJekj4/_1" />
      <ref role="20lvS9" node="owVii8vhsS" resolve="Quit" />
    </node>
    <node concept="PrWs8" id="owVii8veeL" role="PzmwI">
      <ref role="PrY4T" to="tpck:h0TrEE$" resolve="INamedConcept" />
    </node>
  </node>
  <node concept="1TIwiD" id="owVii8veeI">
    <property role="EcuMT" value="441613504646800302" />
    <property role="TrG5h" value="TriggerResponseMapper" />
    <ref role="1TJDcQ" to="tpck:gw2VY9q" resolve="BaseConcept" />
    <node concept="1TJgyj" id="owVii8vefe" role="1TKVEi">
      <property role="IQ2ns" value="441613504646800334" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="keyWords" />
      <property role="20lbJX" value="fLJekj6/_1__n" />
      <ref role="20lvS9" node="owVii8vefg" resolve="KeyWord" />
    </node>
    <node concept="1TJgyj" id="owVii8veeY" role="1TKVEi">
      <property role="IQ2ns" value="441613504646800318" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="response" />
      <property role="20lbJX" value="fLJekj4/_1" />
      <ref role="20lvS9" node="owVii8vef2" resolve="Response" />
    </node>
    <node concept="1TJgyj" id="owVii8veeZ" role="1TKVEi">
      <property role="IQ2ns" value="441613504646800319" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="triggerResponseMapper" />
      <property role="20lbJX" value="fLJekj5/_0__n" />
      <ref role="20lvS9" node="owVii8veeI" resolve="TriggerResponseMapper" />
    </node>
  </node>
  <node concept="1TIwiD" id="owVii8vef2">
    <property role="EcuMT" value="441613504646800322" />
    <property role="TrG5h" value="Response" />
    <property role="R5$K7" value="true" />
    <ref role="1TJDcQ" to="tpck:gw2VY9q" />
  </node>
  <node concept="1TIwiD" id="owVii8vefg">
    <property role="EcuMT" value="441613504646800336" />
    <property role="TrG5h" value="KeyWord" />
    <ref role="1TJDcQ" to="tpck:gw2VY9q" />
    <node concept="1TJgyi" id="owVii8vefh" role="1TKVEl">
      <property role="IQ2nx" value="441613504646800337" />
      <property role="TrG5h" value="keyWord" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
  </node>
  <node concept="1TIwiD" id="owVii8vhsS">
    <property role="EcuMT" value="441613504646813496" />
    <property role="TrG5h" value="Quit" />
    <ref role="1TJDcQ" to="tpck:gw2VY9q" resolve="BaseConcept" />
    <node concept="1TJgyj" id="2q933IQuVvZ" role="1TKVEi">
      <property role="IQ2ns" value="2776764095854786559" />
      <property role="20lmBu" value="fLJjDmT/aggregation" />
      <property role="20kJfa" value="keyWords" />
      <property role="20lbJX" value="fLJekj6/_1__n" />
      <ref role="20lvS9" node="owVii8vefg" resolve="KeyWord" />
    </node>
  </node>
  <node concept="1TIwiD" id="owVii8vhsT">
    <property role="EcuMT" value="441613504646813497" />
    <property role="TrG5h" value="Respond" />
    <ref role="1TJDcQ" node="owVii8vef2" resolve="Response" />
    <node concept="1TJgyi" id="owVii8vhsW" role="1TKVEl">
      <property role="IQ2nx" value="441613504646813500" />
      <property role="TrG5h" value="response" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
  </node>
  <node concept="1TIwiD" id="owVii8vhsZ">
    <property role="EcuMT" value="441613504646813503" />
    <property role="TrG5h" value="Question" />
    <ref role="1TJDcQ" node="owVii8vef2" resolve="Response" />
    <node concept="1TJgyi" id="owVii8vht0" role="1TKVEl">
      <property role="IQ2nx" value="441613504646813504" />
      <property role="TrG5h" value="response" />
      <ref role="AX2Wp" to="tpck:fKAOsGN" resolve="string" />
    </node>
  </node>
</model>

