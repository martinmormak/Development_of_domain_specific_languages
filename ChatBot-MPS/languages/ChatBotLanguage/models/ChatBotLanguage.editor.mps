<?xml version="1.0" encoding="UTF-8"?>
<model ref="r:baac153f-b736-420b-b01e-0c65c3e7fcdd(ChatBotLanguage.editor)">
  <persistence version="9" />
  <languages>
    <use id="18bc6592-03a6-4e29-a83a-7ff23bde13ba" name="jetbrains.mps.lang.editor" version="14" />
    <use id="aee9cad2-acd4-4608-aef2-0004f6a1cdbd" name="jetbrains.mps.lang.actions" version="4" />
    <devkit ref="fbc25dd2-5da4-483a-8b19-70928e1b62d7(jetbrains.mps.devkit.general-purpose)" />
  </languages>
  <imports>
    <import index="ghhj" ref="r:5eec71f1-fad3-43de-896e-1f7309fec7db(ChatBotLanguage.structure)" implicit="true" />
    <import index="tpck" ref="r:00000000-0000-4000-0000-011c89590288(jetbrains.mps.lang.core.structure)" implicit="true" />
  </imports>
  <registry>
    <language id="18bc6592-03a6-4e29-a83a-7ff23bde13ba" name="jetbrains.mps.lang.editor">
      <concept id="1071666914219" name="jetbrains.mps.lang.editor.structure.ConceptEditorDeclaration" flags="ig" index="24kQdi" />
      <concept id="1140524381322" name="jetbrains.mps.lang.editor.structure.CellModel_ListWithRole" flags="ng" index="2czfm3">
        <child id="1140524464360" name="cellLayout" index="2czzBx" />
        <child id="1140524464359" name="emptyCellModel" index="2czzBI" />
      </concept>
      <concept id="1237303669825" name="jetbrains.mps.lang.editor.structure.CellLayout_Indent" flags="nn" index="l2Vlx" />
      <concept id="1237307900041" name="jetbrains.mps.lang.editor.structure.IndentLayoutIndentStyleClassItem" flags="ln" index="lj46D" />
      <concept id="1237308012275" name="jetbrains.mps.lang.editor.structure.IndentLayoutNewLineStyleClassItem" flags="ln" index="ljvvj" />
      <concept id="1237375020029" name="jetbrains.mps.lang.editor.structure.IndentLayoutNewLineChildrenStyleClassItem" flags="ln" index="pj6Ft" />
      <concept id="1080736578640" name="jetbrains.mps.lang.editor.structure.BaseEditorComponent" flags="ig" index="2wURMF">
        <child id="1080736633877" name="cellModel" index="2wV5jI" />
      </concept>
      <concept id="1186414536763" name="jetbrains.mps.lang.editor.structure.BooleanStyleSheetItem" flags="ln" index="VOi$J">
        <property id="1186414551515" name="flag" index="VOm3f" />
      </concept>
      <concept id="1139848536355" name="jetbrains.mps.lang.editor.structure.CellModel_WithRole" flags="ng" index="1$h60E">
        <reference id="1140103550593" name="relationDeclaration" index="1NtTu8" />
      </concept>
      <concept id="1073389446423" name="jetbrains.mps.lang.editor.structure.CellModel_Collection" flags="sn" stub="3013115976261988961" index="3EZMnI">
        <child id="1106270802874" name="cellLayout" index="2iSdaV" />
        <child id="1073389446424" name="childCellModel" index="3EZMnx" />
      </concept>
      <concept id="1073389577006" name="jetbrains.mps.lang.editor.structure.CellModel_Constant" flags="sn" stub="3610246225209162225" index="3F0ifn">
        <property id="1073389577007" name="text" index="3F0ifm" />
      </concept>
      <concept id="1073389658414" name="jetbrains.mps.lang.editor.structure.CellModel_Property" flags="sg" stub="730538219796134133" index="3F0A7n" />
      <concept id="1219418625346" name="jetbrains.mps.lang.editor.structure.IStyleContainer" flags="ngI" index="3F0Thp">
        <child id="1219418656006" name="styleItem" index="3F10Kt" />
      </concept>
      <concept id="1073389882823" name="jetbrains.mps.lang.editor.structure.CellModel_RefNode" flags="sg" stub="730538219795960754" index="3F1sOY" />
      <concept id="1073390211982" name="jetbrains.mps.lang.editor.structure.CellModel_RefNodeList" flags="sg" stub="2794558372793454595" index="3F2HdR" />
      <concept id="1166049232041" name="jetbrains.mps.lang.editor.structure.AbstractComponent" flags="ng" index="1XWOmA">
        <reference id="1166049300910" name="conceptDeclaration" index="1XX52x" />
      </concept>
    </language>
  </registry>
  <node concept="24kQdi" id="owVii8vhr6">
    <ref role="1XX52x" to="ghhj:owVii8veeC" resolve="DialogChatbot" />
    <node concept="3EZMnI" id="owVii8vhr8" role="2wV5jI">
      <node concept="3F0ifn" id="1COCBgi8ZoW" role="3EZMnx">
        <property role="3F0ifm" value="Name: " />
      </node>
      <node concept="3F0A7n" id="owVii8vhrh" role="3EZMnx">
        <ref role="1NtTu8" to="tpck:h0TrG11" resolve="name" />
        <node concept="ljvvj" id="1COCBgi8Zon" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F0ifn" id="1COCBgi8Zp8" role="3EZMnx">
        <property role="3F0ifm" value="Welcome message: " />
      </node>
      <node concept="l2Vlx" id="owVii8vhrb" role="2iSdaV" />
      <node concept="3F0A7n" id="owVii8vhrA" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeE" resolve="WecomeMessage" />
        <node concept="ljvvj" id="1COCBgi8Zo_" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F0ifn" id="1COCBgi8Zpt" role="3EZMnx">
        <property role="3F0ifm" value="Goodbye message: " />
      </node>
      <node concept="3F0A7n" id="owVii8vhrD" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeF" resolve="GoodbyeMessage" />
        <node concept="ljvvj" id="1COCBgi8Zou" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F0ifn" id="1COCBgi8ZpV" role="3EZMnx">
        <property role="3F0ifm" value="No response message: " />
      </node>
      <node concept="3F0A7n" id="owVii8vhrG" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeG" resolve="NoRepsonseMessage" />
        <node concept="ljvvj" id="1COCBgi8Zqp" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F0ifn" id="owVii8vhrK" role="3EZMnx">
        <property role="3F0ifm" value="triggerResponseMapers:" />
        <node concept="ljvvj" id="owVii8vhrL" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F2HdR" id="owVii8vhrM" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeH" resolve="triggerResponseMapers" />
        <node concept="lj46D" id="owVii8vhrN" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="ljvvj" id="owVii8vhrO" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="pj6Ft" id="owVii8vhrP" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="l2Vlx" id="owVii8vhrQ" role="2czzBx" />
      </node>
    </node>
  </node>
  <node concept="24kQdi" id="owVii8vhrR">
    <ref role="1XX52x" to="ghhj:owVii8veeI" resolve="TriggerResponseMapper" />
    <node concept="3EZMnI" id="owVii8vhs0" role="2wV5jI">
      <node concept="3F0ifn" id="owVii8vhse" role="3EZMnx">
        <property role="3F0ifm" value="keyWords:" />
        <node concept="ljvvj" id="owVii8vhsf" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F2HdR" id="owVii8vhsg" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8vefe" resolve="keyWords" />
        <node concept="lj46D" id="owVii8vhsh" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="ljvvj" id="owVii8vhsi" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="pj6Ft" id="owVii8vhsj" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="l2Vlx" id="owVii8vhsk" role="2czzBx" />
        <node concept="3F0ifn" id="5UuLRva$WZM" role="2czzBI" />
      </node>
      <node concept="l2Vlx" id="owVii8vhs3" role="2iSdaV" />
      <node concept="3F0ifn" id="owVii8vhsm" role="3EZMnx">
        <property role="3F0ifm" value="response:" />
        <node concept="ljvvj" id="owVii8vhsn" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F1sOY" id="owVii8vhso" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeY" resolve="response" />
        <node concept="lj46D" id="owVii8vhsp" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="ljvvj" id="owVii8vhsq" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F0ifn" id="1COCBgi7_I0" role="3EZMnx">
        <property role="3F0ifm" value="-" />
      </node>
      <node concept="3F0ifn" id="owVii8vhss" role="3EZMnx">
        <property role="3F0ifm" value="triggerResponseMapper:" />
        <node concept="ljvvj" id="owVii8vhst" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="3F2HdR" id="owVii8vhsu" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8veeZ" resolve="triggerResponseMapper" />
        <node concept="lj46D" id="owVii8vhsv" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="ljvvj" id="owVii8vhsw" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="pj6Ft" id="owVii8vhsx" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
        <node concept="l2Vlx" id="owVii8vhsy" role="2czzBx" />
      </node>
    </node>
  </node>
  <node concept="24kQdi" id="owVii8vhsz">
    <ref role="1XX52x" to="ghhj:owVii8vhsT" resolve="Respond" />
    <node concept="3EZMnI" id="owVii8vht2" role="2wV5jI">
      <node concept="3F0A7n" id="owVii8vht5" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8vhsW" resolve="response" />
        <node concept="ljvvj" id="owVii8vht6" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="l2Vlx" id="owVii8vht4" role="2iSdaV" />
    </node>
  </node>
  <node concept="24kQdi" id="owVii8vhsK">
    <ref role="1XX52x" to="ghhj:owVii8vefg" resolve="KeyWord" />
    <node concept="3EZMnI" id="owVii8vhsM" role="2wV5jI">
      <node concept="3F0A7n" id="owVii8vhsP" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8vefh" resolve="keyWord" />
        <node concept="ljvvj" id="owVii8vhsQ" role="3F10Kt">
          <property role="VOm3f" value="true" />
        </node>
      </node>
      <node concept="l2Vlx" id="owVii8vhsO" role="2iSdaV" />
    </node>
  </node>
  <node concept="24kQdi" id="owVii8vht7">
    <ref role="1XX52x" to="ghhj:owVii8vhsZ" resolve="Question" />
    <node concept="3EZMnI" id="owVii8vht9" role="2wV5jI">
      <node concept="3F0A7n" id="5UuLRva_uFz" role="3EZMnx">
        <ref role="1NtTu8" to="ghhj:owVii8vht0" resolve="response" />
      </node>
      <node concept="l2Vlx" id="owVii8vhtb" role="2iSdaV" />
      <node concept="3F0ifn" id="5UuLRva_uFA" role="3EZMnx">
        <property role="3F0ifm" value="?" />
      </node>
    </node>
  </node>
  <node concept="24kQdi" id="owVii8vhtk">
    <ref role="1XX52x" to="ghhj:owVii8vhsS" resolve="Quit" />
    <node concept="3EZMnI" id="owVii8vhtm" role="2wV5jI">
      <node concept="3F0ifn" id="owVii8vhtp" role="3EZMnx">
        <property role="3F0ifm" value="x" />
      </node>
      <node concept="l2Vlx" id="owVii8vhto" role="2iSdaV" />
    </node>
  </node>
</model>

