<?xml version="1.0" encoding="UTF-8"?>
<model ref="r:7aef8922-a770-4718-ba94-2ca095984e08(ChatBotLanguage.textGen)">
  <persistence version="9" />
  <languages>
    <use id="b83431fe-5c8f-40bc-8a36-65e25f4dd253" name="jetbrains.mps.lang.textGen" version="1" />
    <devkit ref="fa73d85a-ac7f-447b-846c-fcdc41caa600(jetbrains.mps.devkit.aspect.textgen)" />
  </languages>
  <imports>
    <import index="ghhj" ref="r:5eec71f1-fad3-43de-896e-1f7309fec7db(ChatBotLanguage.structure)" implicit="true" />
    <import index="wyt6" ref="6354ebe7-c22a-4a0f-ac54-50b52ab9b065/java:java.lang(JDK/)" implicit="true" />
    <import index="tpck" ref="r:00000000-0000-4000-0000-011c89590288(jetbrains.mps.lang.core.structure)" implicit="true" />
  </imports>
  <registry>
    <language id="f3061a53-9226-4cc5-a443-f952ceaf5816" name="jetbrains.mps.baseLanguage">
      <concept id="1215693861676" name="jetbrains.mps.baseLanguage.structure.BaseAssignmentExpression" flags="nn" index="d038R">
        <child id="1068498886297" name="rValue" index="37vLTx" />
        <child id="1068498886295" name="lValue" index="37vLTJ" />
      </concept>
      <concept id="1215695189714" name="jetbrains.mps.baseLanguage.structure.PlusAssignmentExpression" flags="nn" index="d57v9" />
      <concept id="1153422305557" name="jetbrains.mps.baseLanguage.structure.LessThanOrEqualsExpression" flags="nn" index="2dkUwp" />
      <concept id="1076505808687" name="jetbrains.mps.baseLanguage.structure.WhileStatement" flags="nn" index="2$JKZl">
        <child id="1076505808688" name="condition" index="2$JKZa" />
      </concept>
      <concept id="1239714755177" name="jetbrains.mps.baseLanguage.structure.AbstractUnaryNumberOperation" flags="nn" index="2$Kvd9">
        <child id="1239714902950" name="expression" index="2$L3a6" />
      </concept>
      <concept id="1154032098014" name="jetbrains.mps.baseLanguage.structure.AbstractLoopStatement" flags="nn" index="2LF5Ji">
        <child id="1154032183016" name="body" index="2LFqv$" />
      </concept>
      <concept id="1197027756228" name="jetbrains.mps.baseLanguage.structure.DotExpression" flags="nn" index="2OqwBi">
        <child id="1197027771414" name="operand" index="2Oq$k0" />
        <child id="1197027833540" name="operation" index="2OqNvi" />
      </concept>
      <concept id="1137021947720" name="jetbrains.mps.baseLanguage.structure.ConceptFunction" flags="in" index="2VMwT0">
        <child id="1137022507850" name="body" index="2VODD2" />
      </concept>
      <concept id="1070475926800" name="jetbrains.mps.baseLanguage.structure.StringLiteral" flags="nn" index="Xl_RD">
        <property id="1070475926801" name="value" index="Xl_RC" />
      </concept>
      <concept id="1081236700937" name="jetbrains.mps.baseLanguage.structure.StaticMethodCall" flags="nn" index="2YIFZM">
        <reference id="1144433194310" name="classConcept" index="1Pybhc" />
      </concept>
      <concept id="1070534058343" name="jetbrains.mps.baseLanguage.structure.NullLiteral" flags="nn" index="10Nm6u" />
      <concept id="1070534370425" name="jetbrains.mps.baseLanguage.structure.IntegerType" flags="in" index="10Oyi0" />
      <concept id="1068431474542" name="jetbrains.mps.baseLanguage.structure.VariableDeclaration" flags="ng" index="33uBYm">
        <child id="1068431790190" name="initializer" index="33vP2m" />
      </concept>
      <concept id="1068498886296" name="jetbrains.mps.baseLanguage.structure.VariableReference" flags="nn" index="37vLTw">
        <reference id="1068581517664" name="variableDeclaration" index="3cqZAo" />
      </concept>
      <concept id="1068498886294" name="jetbrains.mps.baseLanguage.structure.AssignmentExpression" flags="nn" index="37vLTI" />
      <concept id="4972933694980447171" name="jetbrains.mps.baseLanguage.structure.BaseVariableDeclaration" flags="ng" index="19Szcq">
        <child id="5680397130376446158" name="type" index="1tU5fm" />
      </concept>
      <concept id="1068580123155" name="jetbrains.mps.baseLanguage.structure.ExpressionStatement" flags="nn" index="3clFbF">
        <child id="1068580123156" name="expression" index="3clFbG" />
      </concept>
      <concept id="1068580123157" name="jetbrains.mps.baseLanguage.structure.Statement" flags="nn" index="3clFbH" />
      <concept id="1068580123159" name="jetbrains.mps.baseLanguage.structure.IfStatement" flags="nn" index="3clFbJ">
        <child id="1068580123160" name="condition" index="3clFbw" />
        <child id="1068580123161" name="ifTrue" index="3clFbx" />
      </concept>
      <concept id="1068580123136" name="jetbrains.mps.baseLanguage.structure.StatementList" flags="sn" stub="5293379017992965193" index="3clFbS">
        <child id="1068581517665" name="statement" index="3cqZAp" />
      </concept>
      <concept id="1068580320020" name="jetbrains.mps.baseLanguage.structure.IntegerConstant" flags="nn" index="3cmrfG">
        <property id="1068580320021" name="value" index="3cmrfH" />
      </concept>
      <concept id="1068581242864" name="jetbrains.mps.baseLanguage.structure.LocalVariableDeclarationStatement" flags="nn" index="3cpWs8">
        <child id="1068581242865" name="localVariableDeclaration" index="3cpWs9" />
      </concept>
      <concept id="1068581242863" name="jetbrains.mps.baseLanguage.structure.LocalVariableDeclaration" flags="nr" index="3cpWsn" />
      <concept id="1081516740877" name="jetbrains.mps.baseLanguage.structure.NotExpression" flags="nn" index="3fqX7Q">
        <child id="1081516765348" name="expression" index="3fr31v" />
      </concept>
      <concept id="1204053956946" name="jetbrains.mps.baseLanguage.structure.IMethodCall" flags="ngI" index="1ndlxa">
        <reference id="1068499141037" name="baseMethodDeclaration" index="37wK5l" />
        <child id="1068499141038" name="actualArgument" index="37wK5m" />
      </concept>
      <concept id="1081773326031" name="jetbrains.mps.baseLanguage.structure.BinaryOperation" flags="nn" index="3uHJSO">
        <child id="1081773367579" name="rightExpression" index="3uHU7w" />
        <child id="1081773367580" name="leftExpression" index="3uHU7B" />
      </concept>
      <concept id="1214918800624" name="jetbrains.mps.baseLanguage.structure.PostfixIncrementExpression" flags="nn" index="3uNrnE" />
      <concept id="1073239437375" name="jetbrains.mps.baseLanguage.structure.NotEqualsExpression" flags="nn" index="3y3z36" />
      <concept id="1144230876926" name="jetbrains.mps.baseLanguage.structure.AbstractForStatement" flags="nn" index="1DupvO">
        <child id="1144230900587" name="variable" index="1Duv9x" />
      </concept>
      <concept id="1144231330558" name="jetbrains.mps.baseLanguage.structure.ForStatement" flags="nn" index="1Dw8fO">
        <child id="1144231399730" name="condition" index="1Dwp0S" />
        <child id="1144231408325" name="iteration" index="1Dwrff" />
      </concept>
      <concept id="1080120340718" name="jetbrains.mps.baseLanguage.structure.AndExpression" flags="nn" index="1Wc70l" />
    </language>
    <language id="b83431fe-5c8f-40bc-8a36-65e25f4dd253" name="jetbrains.mps.lang.textGen">
      <concept id="45307784116571022" name="jetbrains.mps.lang.textGen.structure.FilenameFunction" flags="ig" index="29tfMY" />
      <concept id="8931911391946696733" name="jetbrains.mps.lang.textGen.structure.ExtensionDeclaration" flags="in" index="9MYSb" />
      <concept id="1237305208784" name="jetbrains.mps.lang.textGen.structure.NewLineAppendPart" flags="ng" index="l8MVK" />
      <concept id="1237305334312" name="jetbrains.mps.lang.textGen.structure.NodeAppendPart" flags="ng" index="l9hG8">
        <child id="1237305790512" name="value" index="lb14g" />
      </concept>
      <concept id="1237305491868" name="jetbrains.mps.lang.textGen.structure.CollectionAppendPart" flags="ng" index="l9S2W">
        <property id="1237306003719" name="separator" index="lbP0B" />
        <property id="1237983969951" name="withSeparator" index="XA4eZ" />
        <child id="1237305945551" name="list" index="lbANJ" />
      </concept>
      <concept id="1237305557638" name="jetbrains.mps.lang.textGen.structure.ConstantStringAppendPart" flags="ng" index="la8eA">
        <property id="1237305576108" name="value" index="lacIc" />
      </concept>
      <concept id="1237306079178" name="jetbrains.mps.lang.textGen.structure.AppendOperation" flags="nn" index="lc7rE">
        <child id="1237306115446" name="part" index="lcghm" />
      </concept>
      <concept id="1233670071145" name="jetbrains.mps.lang.textGen.structure.ConceptTextGenDeclaration" flags="ig" index="WtQ9Q">
        <reference id="1233670257997" name="conceptDeclaration" index="WuzLi" />
        <child id="45307784116711884" name="filename" index="29tGrW" />
        <child id="1233749296504" name="textGenBlock" index="11c4hB" />
        <child id="7991274449437422201" name="extension" index="33IsuW" />
        <child id="7844911294523354450" name="filePath" index="1Knhgg" />
      </concept>
      <concept id="1233748055915" name="jetbrains.mps.lang.textGen.structure.NodeParameter" flags="nn" index="117lpO" />
      <concept id="1233749247888" name="jetbrains.mps.lang.textGen.structure.GenerateTextDeclaration" flags="in" index="11bSqf" />
      <concept id="7844911294523361055" name="jetbrains.mps.lang.textGen.structure.FilePathQuery" flags="ig" index="1KnnTt" />
    </language>
    <language id="7866978e-a0f0-4cc7-81bc-4d213d9375e1" name="jetbrains.mps.lang.smodel">
      <concept id="1177026924588" name="jetbrains.mps.lang.smodel.structure.RefConcept_Reference" flags="nn" index="chp4Y">
        <reference id="1177026940964" name="conceptDeclaration" index="cht4Q" />
      </concept>
      <concept id="1139613262185" name="jetbrains.mps.lang.smodel.structure.Node_GetParentOperation" flags="nn" index="1mfA1w" />
      <concept id="1139621453865" name="jetbrains.mps.lang.smodel.structure.Node_IsInstanceOfOperation" flags="nn" index="1mIQ4w">
        <child id="1177027386292" name="conceptArgument" index="cj9EA" />
      </concept>
      <concept id="1138055754698" name="jetbrains.mps.lang.smodel.structure.SNodeType" flags="in" index="3Tqbb2" />
      <concept id="1138056022639" name="jetbrains.mps.lang.smodel.structure.SPropertyAccess" flags="nn" index="3TrcHB">
        <reference id="1138056395725" name="property" index="3TsBF5" />
      </concept>
      <concept id="1138056143562" name="jetbrains.mps.lang.smodel.structure.SLinkAccess" flags="nn" index="3TrEf2">
        <reference id="1138056516764" name="link" index="3Tt5mk" />
      </concept>
      <concept id="1138056282393" name="jetbrains.mps.lang.smodel.structure.SLinkListAccess" flags="nn" index="3Tsc0h">
        <reference id="1138056546658" name="link" index="3TtcxE" />
      </concept>
    </language>
    <language id="ceab5195-25ea-4f22-9b92-103b95ca8c0c" name="jetbrains.mps.lang.core">
      <concept id="1169194658468" name="jetbrains.mps.lang.core.structure.INamedConcept" flags="ngI" index="TrEIO">
        <property id="1169194664001" name="name" index="TrG5h" />
      </concept>
    </language>
    <language id="83888646-71ce-4f1c-9c53-c54016f6ad4f" name="jetbrains.mps.baseLanguage.collections">
      <concept id="1153943597977" name="jetbrains.mps.baseLanguage.collections.structure.ForEachStatement" flags="nn" index="2Gpval">
        <child id="1153944400369" name="variable" index="2Gsz3X" />
        <child id="1153944424730" name="inputSequence" index="2GsD0m" />
      </concept>
      <concept id="1153944193378" name="jetbrains.mps.baseLanguage.collections.structure.ForEachVariable" flags="nr" index="2GrKxI" />
      <concept id="1153944233411" name="jetbrains.mps.baseLanguage.collections.structure.ForEachVariableReference" flags="nn" index="2GrUjf">
        <reference id="1153944258490" name="variable" index="2Gs0qQ" />
      </concept>
    </language>
  </registry>
  <node concept="WtQ9Q" id="6GrBbmj4ulk">
    <ref role="WuzLi" to="ghhj:owVii8vefg" resolve="KeyWord" />
    <node concept="11bSqf" id="6GrBbmj4ull" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj4ulm" role="2VODD2">
        <node concept="lc7rE" id="6GrBbmj4umh" role="3cqZAp">
          <node concept="l9hG8" id="6GrBbmj4umF" role="lcghm">
            <node concept="2YIFZM" id="6GrBbmj4vzY" role="lb14g">
              <ref role="37wK5l" to="wyt6:~String.valueOf(java.lang.Object)" resolve="valueOf" />
              <ref role="1Pybhc" to="wyt6:~String" resolve="String" />
              <node concept="2OqwBi" id="6GrBbmj4vM_" role="37wK5m">
                <node concept="117lpO" id="6GrBbmj4vAu" role="2Oq$k0" />
                <node concept="3TrcHB" id="6GrBbmj4xN4" role="2OqNvi">
                  <ref role="3TsBF5" to="ghhj:owVii8vefh" resolve="keyWord" />
                </node>
              </node>
            </node>
          </node>
        </node>
      </node>
    </node>
  </node>
  <node concept="WtQ9Q" id="6GrBbmj4y9p">
    <ref role="WuzLi" to="ghhj:owVii8vhsT" resolve="Respond" />
    <node concept="11bSqf" id="6GrBbmj4y9q" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj4y9r" role="2VODD2">
        <node concept="lc7rE" id="6GrBbmj4y9O" role="3cqZAp">
          <node concept="l9hG8" id="6GrBbmj4yae" role="lcghm">
            <node concept="2YIFZM" id="6GrBbmj4ycn" role="lb14g">
              <ref role="37wK5l" to="wyt6:~String.valueOf(java.lang.Object)" resolve="valueOf" />
              <ref role="1Pybhc" to="wyt6:~String" resolve="String" />
              <node concept="2OqwBi" id="6GrBbmj4yrS" role="37wK5m">
                <node concept="117lpO" id="6GrBbmj4yeR" role="2Oq$k0" />
                <node concept="3TrcHB" id="6GrBbmj4ySP" role="2OqNvi">
                  <ref role="3TsBF5" to="ghhj:owVii8vhsW" resolve="response" />
                </node>
              </node>
            </node>
          </node>
        </node>
      </node>
    </node>
  </node>
  <node concept="WtQ9Q" id="6GrBbmj4zfn">
    <ref role="WuzLi" to="ghhj:owVii8vhsZ" resolve="Question" />
    <node concept="11bSqf" id="6GrBbmj4zfo" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj4zfp" role="2VODD2">
        <node concept="lc7rE" id="6GrBbmj4zfM" role="3cqZAp">
          <node concept="l9hG8" id="6GrBbmj4zgU" role="lcghm">
            <node concept="2YIFZM" id="6GrBbmj4zji" role="lb14g">
              <ref role="37wK5l" to="wyt6:~String.valueOf(java.lang.Object)" resolve="valueOf" />
              <ref role="1Pybhc" to="wyt6:~String" resolve="String" />
              <node concept="2OqwBi" id="6GrBbmj4zyN" role="37wK5m">
                <node concept="117lpO" id="6GrBbmj4zlM" role="2Oq$k0" />
                <node concept="3TrcHB" id="6GrBbmj4zR6" role="2OqNvi">
                  <ref role="3TsBF5" to="ghhj:owVii8vht0" resolve="response" />
                </node>
              </node>
            </node>
          </node>
          <node concept="la8eA" id="6GrBbmj4$f1" role="lcghm">
            <property role="lacIc" value="?" />
          </node>
        </node>
      </node>
    </node>
  </node>
  <node concept="WtQ9Q" id="6GrBbmj4HyN">
    <ref role="WuzLi" to="ghhj:owVii8vhsS" resolve="Quit" />
    <node concept="11bSqf" id="6GrBbmj4HyO" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj4HyP" role="2VODD2">
        <node concept="lc7rE" id="6GrBbmj4Hze" role="3cqZAp">
          <node concept="la8eA" id="6GrBbmj4HzC" role="lcghm">
            <property role="lacIc" value="&lt; " />
          </node>
          <node concept="l9S2W" id="6GrBbmj4H$M" role="lcghm">
            <property role="XA4eZ" value="true" />
            <property role="lbP0B" value=" | " />
            <node concept="2OqwBi" id="6GrBbmj4HF6" role="lbANJ">
              <node concept="117lpO" id="6GrBbmj4H_e" role="2Oq$k0" />
              <node concept="3Tsc0h" id="6GrBbmj4HUS" role="2OqNvi">
                <ref role="3TtcxE" to="ghhj:2q933IQuVvZ" resolve="keyWords" />
              </node>
            </node>
          </node>
          <node concept="la8eA" id="6GrBbmj4HXO" role="lcghm">
            <property role="lacIc" value=" &gt;" />
          </node>
        </node>
      </node>
    </node>
  </node>
  <node concept="WtQ9Q" id="6GrBbmj4YJC">
    <ref role="WuzLi" to="ghhj:owVii8veeI" resolve="TriggerResponseMapper" />
    <node concept="11bSqf" id="6GrBbmj4YJD" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj4YJE" role="2VODD2">
        <node concept="3clFbH" id="2IUuwqLrPaR" role="3cqZAp" />
        <node concept="3cpWs8" id="6HyBP7w352e" role="3cqZAp">
          <node concept="3cpWsn" id="6HyBP7w352h" role="3cpWs9">
            <property role="TrG5h" value="repeat" />
            <node concept="10Oyi0" id="6HyBP7w352c" role="1tU5fm" />
            <node concept="3cmrfG" id="6HyBP7w3Bvn" role="33vP2m">
              <property role="3cmrfH" value="0" />
            </node>
          </node>
        </node>
        <node concept="3clFbJ" id="2IUuwqLr3TV" role="3cqZAp">
          <node concept="3clFbS" id="2IUuwqLr3TX" role="3clFbx">
            <node concept="3clFbF" id="2IUuwqLrpt7" role="3cqZAp">
              <node concept="37vLTI" id="2IUuwqLrtgc" role="3clFbG">
                <node concept="3cmrfG" id="2IUuwqLrtgG" role="37vLTx">
                  <property role="3cmrfH" value="1" />
                </node>
                <node concept="37vLTw" id="2IUuwqLrpt5" role="37vLTJ">
                  <ref role="3cqZAo" node="6HyBP7w352h" resolve="repeat" />
                </node>
              </node>
            </node>
            <node concept="3cpWs8" id="2IUuwqLrbRj" role="3cqZAp">
              <node concept="3cpWsn" id="2IUuwqLrbRk" role="3cpWs9">
                <property role="TrG5h" value="parentNode" />
                <node concept="2OqwBi" id="2IUuwqLrbZW" role="33vP2m">
                  <node concept="117lpO" id="2IUuwqLrbSY" role="2Oq$k0" />
                  <node concept="1mfA1w" id="2IUuwqLre1w" role="2OqNvi" />
                </node>
                <node concept="3Tqbb2" id="2IUuwqLrtMp" role="1tU5fm" />
              </node>
            </node>
            <node concept="2$JKZl" id="2IUuwqLr4UL" role="3cqZAp">
              <node concept="3clFbS" id="2IUuwqLr4UN" role="2LFqv$">
                <node concept="3clFbF" id="2IUuwqLr5yE" role="3cqZAp">
                  <node concept="d57v9" id="2IUuwqLr7sd" role="3clFbG">
                    <node concept="3cmrfG" id="2IUuwqLr7sE" role="37vLTx">
                      <property role="3cmrfH" value="1" />
                    </node>
                    <node concept="37vLTw" id="2IUuwqLr5yD" role="37vLTJ">
                      <ref role="3cqZAo" node="6HyBP7w352h" resolve="repeat" />
                    </node>
                  </node>
                </node>
                <node concept="3clFbF" id="2IUuwqLrupA" role="3cqZAp">
                  <node concept="37vLTI" id="2IUuwqLruZ6" role="3clFbG">
                    <node concept="2OqwBi" id="2IUuwqLrv8K" role="37vLTx">
                      <node concept="37vLTw" id="2IUuwqLrv1_" role="2Oq$k0">
                        <ref role="3cqZAo" node="2IUuwqLrbRk" resolve="parentNode" />
                      </node>
                      <node concept="1mfA1w" id="2IUuwqLrvkX" role="2OqNvi" />
                    </node>
                    <node concept="37vLTw" id="2IUuwqLrup$" role="37vLTJ">
                      <ref role="3cqZAo" node="2IUuwqLrbRk" resolve="parentNode" />
                    </node>
                  </node>
                </node>
              </node>
              <node concept="1Wc70l" id="2IUuwqLre3x" role="2$JKZa">
                <node concept="3fqX7Q" id="2IUuwqLrugq" role="3uHU7w">
                  <node concept="2OqwBi" id="2IUuwqLrugs" role="3fr31v">
                    <node concept="2OqwBi" id="2IUuwqLruwT" role="2Oq$k0">
                      <node concept="37vLTw" id="2IUuwqLrugt" role="2Oq$k0">
                        <ref role="3cqZAo" node="2IUuwqLrbRk" resolve="parentNode" />
                      </node>
                      <node concept="1mfA1w" id="2IUuwqLruIy" role="2OqNvi" />
                    </node>
                    <node concept="1mIQ4w" id="2IUuwqLrugu" role="2OqNvi">
                      <node concept="chp4Y" id="2IUuwqLrugv" role="cj9EA">
                        <ref role="cht4Q" to="ghhj:owVii8veeC" resolve="DialogChatbot" />
                      </node>
                    </node>
                  </node>
                </node>
                <node concept="3y3z36" id="2IUuwqLr5pD" role="3uHU7B">
                  <node concept="10Nm6u" id="2IUuwqLr5vi" role="3uHU7w" />
                  <node concept="37vLTw" id="2IUuwqLrvrr" role="3uHU7B">
                    <ref role="3cqZAo" node="2IUuwqLrbRk" resolve="parentNode" />
                  </node>
                </node>
              </node>
            </node>
          </node>
          <node concept="3fqX7Q" id="2IUuwqLr4Jb" role="3clFbw">
            <node concept="2OqwBi" id="2IUuwqLr4Jd" role="3fr31v">
              <node concept="2OqwBi" id="2IUuwqLr4Je" role="2Oq$k0">
                <node concept="117lpO" id="2IUuwqLr4Jf" role="2Oq$k0" />
                <node concept="1mfA1w" id="2IUuwqLr4Jg" role="2OqNvi" />
              </node>
              <node concept="1mIQ4w" id="2IUuwqLr4Jh" role="2OqNvi">
                <node concept="chp4Y" id="2IUuwqLr4Ji" role="cj9EA">
                  <ref role="cht4Q" to="ghhj:owVii8veeC" resolve="DialogChatbot" />
                </node>
              </node>
            </node>
          </node>
        </node>
        <node concept="3clFbH" id="2IUuwqLs40f" role="3cqZAp" />
        <node concept="lc7rE" id="6GrBbmj4YK3" role="3cqZAp">
          <node concept="l9S2W" id="6GrBbmj4YKt" role="lcghm">
            <property role="XA4eZ" value="true" />
            <property role="lbP0B" value=" | " />
            <node concept="2OqwBi" id="6GrBbmj4YQL" role="lbANJ">
              <node concept="117lpO" id="6GrBbmj4YKT" role="2Oq$k0" />
              <node concept="3Tsc0h" id="6GrBbmj4Ze8" role="2OqNvi">
                <ref role="3TtcxE" to="ghhj:owVii8vefe" resolve="keyWords" />
              </node>
            </node>
          </node>
          <node concept="la8eA" id="6GrBbmj6DVc" role="lcghm">
            <property role="lacIc" value=" -&gt; " />
          </node>
          <node concept="l9hG8" id="6GrBbmj51G$" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj51NK" role="lb14g">
              <node concept="117lpO" id="6GrBbmj51Hd" role="2Oq$k0" />
              <node concept="3TrEf2" id="6GrBbmj52ck" role="2OqNvi">
                <ref role="3Tt5mk" to="ghhj:owVii8veeY" resolve="response" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj52i6" role="lcghm" />
        </node>
        <node concept="2Gpval" id="6GrBbmj5e_p" role="3cqZAp">
          <node concept="2GrKxI" id="6GrBbmj5e_r" role="2Gsz3X">
            <property role="TrG5h" value="triggerResponse" />
          </node>
          <node concept="2OqwBi" id="6GrBbmj5eOL" role="2GsD0m">
            <node concept="117lpO" id="6GrBbmj5eGY" role="2Oq$k0" />
            <node concept="3Tsc0h" id="6GrBbmj5f4$" role="2OqNvi">
              <ref role="3TtcxE" to="ghhj:owVii8veeZ" resolve="triggerResponseMapper" />
            </node>
          </node>
          <node concept="3clFbS" id="6GrBbmj5e_v" role="2LFqv$">
            <node concept="1Dw8fO" id="6GrBbmj7Bdr" role="3cqZAp">
              <node concept="3clFbS" id="6GrBbmj7Bdt" role="2LFqv$">
                <node concept="lc7rE" id="6GrBbmj7DxG" role="3cqZAp">
                  <node concept="la8eA" id="6GrBbmj7Dy8" role="lcghm">
                    <property role="lacIc" value="-" />
                  </node>
                </node>
              </node>
              <node concept="3cpWsn" id="6GrBbmj7Bdu" role="1Duv9x">
                <property role="TrG5h" value="i" />
                <node concept="10Oyi0" id="6GrBbmj7BdR" role="1tU5fm" />
                <node concept="3cmrfG" id="6GrBbmj7DwS" role="33vP2m">
                  <property role="3cmrfH" value="0" />
                </node>
              </node>
              <node concept="2dkUwp" id="2IUuwqLrPvl" role="1Dwp0S">
                <node concept="37vLTw" id="6GrBbmj7BeC" role="3uHU7B">
                  <ref role="3cqZAo" node="6GrBbmj7Bdu" resolve="i" />
                </node>
                <node concept="37vLTw" id="6GrBbmj7Ko5" role="3uHU7w">
                  <ref role="3cqZAo" node="6HyBP7w352h" resolve="repeat" />
                </node>
              </node>
              <node concept="3uNrnE" id="6GrBbmj7Dm6" role="1Dwrff">
                <node concept="37vLTw" id="6GrBbmj7Dm8" role="2$L3a6">
                  <ref role="3cqZAo" node="6GrBbmj7Bdu" resolve="i" />
                </node>
              </node>
            </node>
            <node concept="lc7rE" id="6GrBbmj5f8G" role="3cqZAp">
              <node concept="la8eA" id="6GrBbmj7Dzi" role="lcghm">
                <property role="lacIc" value=" " />
              </node>
              <node concept="l9hG8" id="6GrBbmj5faj" role="lcghm">
                <node concept="2GrUjf" id="6GrBbmj5faP" role="lb14g">
                  <ref role="2Gs0qQ" node="6GrBbmj5e_r" resolve="triggerResponse" />
                </node>
              </node>
            </node>
          </node>
        </node>
      </node>
    </node>
  </node>
  <node concept="WtQ9Q" id="6GrBbmj5qzv">
    <ref role="WuzLi" to="ghhj:owVii8veeC" resolve="DialogChatbot" />
    <node concept="29tfMY" id="6GrBbmj5qzw" role="29tGrW">
      <node concept="3clFbS" id="6GrBbmj5qzx" role="2VODD2">
        <node concept="3clFbF" id="6GrBbmj5r4g" role="3cqZAp">
          <node concept="2OqwBi" id="68ey85Gh6N1" role="3clFbG">
            <node concept="117lpO" id="68ey85Gh6oU" role="2Oq$k0" />
            <node concept="3TrcHB" id="68ey85Gh8IJ" role="2OqNvi">
              <ref role="3TsBF5" to="tpck:h0TrG11" resolve="name" />
            </node>
          </node>
        </node>
      </node>
    </node>
    <node concept="11bSqf" id="6GrBbmj5rmt" role="11c4hB">
      <node concept="3clFbS" id="6GrBbmj5rmu" role="2VODD2">
        <node concept="lc7rE" id="6GrBbmj5rmU" role="3cqZAp">
          <node concept="la8eA" id="6GrBbmj5rnk" role="lcghm">
            <property role="lacIc" value="&quot;name&quot;" />
          </node>
          <node concept="la8eA" id="6GrBbmj5rW8" role="lcghm">
            <property role="lacIc" value="\t" />
          </node>
          <node concept="l9hG8" id="6GrBbmj5rpd" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5rx3" role="lb14g">
              <node concept="117lpO" id="6GrBbmj5rpI" role="2Oq$k0" />
              <node concept="3TrcHB" id="6GrBbmj5rNq" role="2OqNvi">
                <ref role="3TsBF5" to="tpck:h0TrG11" resolve="name" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj5rY2" role="lcghm" />
          <node concept="la8eA" id="6GrBbmj5rZ_" role="lcghm">
            <property role="lacIc" value="&quot;intro&quot;" />
          </node>
          <node concept="la8eA" id="6GrBbmj5s4F" role="lcghm">
            <property role="lacIc" value="\t" />
          </node>
          <node concept="l9hG8" id="6GrBbmj5s8F" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5sgT" role="lb14g">
              <node concept="117lpO" id="6GrBbmj5s9$" role="2Oq$k0" />
              <node concept="3TrcHB" id="6GrBbmj5sD2" role="2OqNvi">
                <ref role="3TsBF5" to="ghhj:owVii8veeE" resolve="WecomeMessage" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj5sEX" role="lcghm" />
          <node concept="la8eA" id="6GrBbmj5sHg" role="lcghm">
            <property role="lacIc" value="&quot;outro&quot;" />
          </node>
          <node concept="la8eA" id="6GrBbmj5sNs" role="lcghm">
            <property role="lacIc" value="\t" />
          </node>
          <node concept="l9hG8" id="6GrBbmj5sQ9" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5sYJ" role="lb14g">
              <node concept="117lpO" id="6GrBbmj5sRq" role="2Oq$k0" />
              <node concept="3TrcHB" id="6GrBbmj5tm_" role="2OqNvi">
                <ref role="3TsBF5" to="ghhj:owVii8veeF" resolve="GoodbyeMessage" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj5toS" role="lcghm" />
          <node concept="la8eA" id="6GrBbmj5trV" role="lcghm">
            <property role="lacIc" value="&quot;noResponse&quot;" />
          </node>
          <node concept="la8eA" id="6GrBbmj5tyx" role="lcghm">
            <property role="lacIc" value="\t" />
          </node>
          <node concept="l9hG8" id="6GrBbmj5t_V" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5tIT" role="lb14g">
              <node concept="117lpO" id="6GrBbmj5tB$" role="2Oq$k0" />
              <node concept="3TrcHB" id="6GrBbmj5u1P" role="2OqNvi">
                <ref role="3TsBF5" to="ghhj:owVii8veeG" resolve="NoRepsonseMessage" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj5u4w" role="lcghm" />
          <node concept="l8MVK" id="6GrBbmj5u8j" role="lcghm" />
          <node concept="l9S2W" id="6GrBbmj5EPu" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5EXO" role="lbANJ">
              <node concept="117lpO" id="6GrBbmj5ERq" role="2Oq$k0" />
              <node concept="3Tsc0h" id="6GrBbmj5FgH" role="2OqNvi">
                <ref role="3TtcxE" to="ghhj:owVii8veeH" resolve="triggerResponseMapers" />
              </node>
            </node>
          </node>
          <node concept="l8MVK" id="6GrBbmj5Fjg" role="lcghm" />
          <node concept="l8MVK" id="6GrBbmj5Fnj" role="lcghm" />
          <node concept="l9hG8" id="6GrBbmj5Frm" role="lcghm">
            <node concept="2OqwBi" id="6GrBbmj5FuE" role="lb14g">
              <node concept="117lpO" id="6GrBbmj5Ftv" role="2Oq$k0" />
              <node concept="3TrEf2" id="6GrBbmj5Fwu" role="2OqNvi">
                <ref role="3Tt5mk" to="ghhj:2q933IQuVvW" resolve="quit" />
              </node>
            </node>
          </node>
        </node>
      </node>
    </node>
    <node concept="1KnnTt" id="68ey85GhnhE" role="1Knhgg">
      <node concept="3clFbS" id="68ey85GhnhF" role="2VODD2">
        <node concept="3clFbF" id="68ey85GhnSC" role="3cqZAp">
          <node concept="Xl_RD" id="68ey85GhnSB" role="3clFbG">
            <property role="Xl_RC" value="../../../../ChatBot-Generator/templates/" />
          </node>
        </node>
      </node>
    </node>
    <node concept="9MYSb" id="68ey85GhwEB" role="33IsuW">
      <node concept="3clFbS" id="68ey85GhwEC" role="2VODD2">
        <node concept="3clFbF" id="68ey85Ghx1P" role="3cqZAp">
          <node concept="Xl_RD" id="68ey85Ghx1O" role="3clFbG">
            <property role="Xl_RC" value="txt" />
          </node>
        </node>
      </node>
    </node>
  </node>
</model>

