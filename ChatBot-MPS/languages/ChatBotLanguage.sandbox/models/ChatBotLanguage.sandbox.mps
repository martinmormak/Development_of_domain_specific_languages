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
    <node concept="2en0Ua" id="IXFcyRS0ku" role="2en0U9">
      <node concept="2en0Ua" id="IXFcyRS0kY" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRS0lg" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0lh" role="2en0VE">
            <property role="2en0VP" value="caramel" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0lj" role="2en0VE">
            <property role="2en0VP" value="karamel" />
          </node>
          <node concept="2envCt" id="IXFcyRS0lk" role="2en0Uq">
            <property role="2envCo" value="We will get you your caramel ice cream right away." />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRS0l9" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0la" role="2en0VE">
            <property role="2en0VP" value="cookies" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0lc" role="2en0VE">
            <property role="2en0VP" value="susienky" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0ld" role="2en0VE">
            <property role="2en0VP" value="sušienky" />
          </node>
          <node concept="2envCt" id="IXFcyRS0le" role="2en0Uq">
            <property role="2envCo" value="We will get you your cookies ice cream right away." />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRS0kZ" role="2en0VE">
          <property role="2en0VP" value="knock" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l1" role="2en0VE">
          <property role="2en0VP" value="mc" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l2" role="2en0VE">
          <property role="2en0VP" value="flurry" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l3" role="2en0VE">
          <property role="2en0VP" value="off" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l4" role="2en0VE">
          <property role="2en0VP" value="ice" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l5" role="2en0VE">
          <property role="2en0VP" value="cream" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0l6" role="2en0VE">
          <property role="2en0VP" value="zmrzlina" />
        </node>
        <node concept="2envCr" id="IXFcyRS0l7" role="2en0Uq">
          <property role="2envD$" value="What kind of DefinitelyNotMCFlurryKnockOff would you like, we offer cookies and caramel flavour" />
        </node>
      </node>
      <node concept="2en0Ua" id="IXFcyRS0kC" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRS0kS" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0kT" role="2en0VE">
            <property role="2en0VP" value="no" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0kV" role="2en0VE">
            <property role="2en0VP" value="nie" />
          </node>
          <node concept="2envCt" id="IXFcyRS0kW" role="2en0Uq">
            <property role="2envCo" value="Allright so no whipped cream for the apple pie." />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRS0kD" role="2en0VE">
          <property role="2en0VP" value="apple" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0kG" role="2en0VE">
          <property role="2en0VP" value="jablko" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0kH" role="2en0VE">
          <property role="2en0VP" value="kolac" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0kJ" role="2en0VE">
          <property role="2en0VP" value="pie" />
        </node>
        <node concept="2envCr" id="IXFcyRS0kK" role="2en0Uq">
          <property role="2envD$" value="Would you like whipped cream with your apple pie" />
        </node>
      </node>
      <node concept="2en0VO" id="IXFcyRS0kv" role="2en0VE">
        <property role="2en0VP" value="ice cream" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0ky" role="2en0VE">
        <property role="2en0VP" value="cream" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0kz" role="2en0VE">
        <property role="2en0VP" value="desert" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0k$" role="2en0VE">
        <property role="2en0VP" value="zmrzlina" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0k_" role="2en0VE">
        <property role="2en0VP" value="dezert" />
      </node>
      <node concept="2envCr" id="IXFcyRS0kA" role="2en0Uq">
        <property role="2envD$" value="What kind of desert would you like, we offer DefinitelyNotMCFlurryKnockOff and apple pie" />
      </node>
    </node>
    <node concept="2en0Ua" id="IXFcyRRMr_" role="2en0U9">
      <node concept="2en0Ua" id="IXFcyRS0ja" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRS0jn" role="2en0Ur">
          <node concept="2en0Ua" id="IXFcyRS0k4" role="2en0Ur">
            <node concept="2en0Ua" id="IXFcyRS0kn" role="2en0Ur">
              <node concept="2en0VO" id="IXFcyRS0ko" role="2en0VE">
                <property role="2en0VP" value="fanta" />
              </node>
              <node concept="2envCt" id="IXFcyRS0kr" role="2en0Uq">
                <property role="2envCo" value="So beef burger with sweet potato fries and fanta." />
              </node>
            </node>
            <node concept="2en0Ua" id="IXFcyRS0kg" role="2en0Ur">
              <node concept="2en0VO" id="IXFcyRS0kh" role="2en0VE">
                <property role="2en0VP" value="coca" />
              </node>
              <node concept="2en0VO" id="IXFcyRS0kj" role="2en0VE">
                <property role="2en0VP" value="cola" />
              </node>
              <node concept="2en0VO" id="IXFcyRS0kk" role="2en0VE">
                <property role="2en0VP" value="kofola" />
              </node>
              <node concept="2envCt" id="IXFcyRS0kl" role="2en0Uq">
                <property role="2envCo" value="So beef burger with sweet potato fries and coca cola." />
              </node>
            </node>
            <node concept="2en0Ua" id="IXFcyRS0ka" role="2en0Ur">
              <node concept="2en0VO" id="IXFcyRS0kb" role="2en0VE">
                <property role="2en0VP" value="no" />
              </node>
              <node concept="2en0VO" id="IXFcyRS0kd" role="2en0VE">
                <property role="2en0VP" value="nie" />
              </node>
              <node concept="2envCt" id="IXFcyRS0ke" role="2en0Uq">
                <property role="2envCo" value="So no drink with your order, we'll make your order as fast as possible." />
              </node>
            </node>
            <node concept="2en0VO" id="IXFcyRS0k5" role="2en0VE">
              <property role="2en0VP" value="sweet" />
            </node>
            <node concept="2en0VO" id="IXFcyRS0k7" role="2en0VE">
              <property role="2en0VP" value="batat" />
            </node>
            <node concept="2envCr" id="IXFcyRS0k8" role="2en0Uq">
              <property role="2envD$" value="So beef burger with sweet potato fries, would you like a drink with that" />
            </node>
          </node>
          <node concept="2en0Ua" id="IXFcyRS0jU" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRS0jV" role="2en0VE">
              <property role="2en0VP" value="clasic" />
            </node>
            <node concept="2en0VO" id="IXFcyRS0jX" role="2en0VE">
              <property role="2en0VP" value="klasicke" />
            </node>
            <node concept="2envCt" id="IXFcyRS0k2" role="2en0Uq">
              <property role="2envCo" value="I have added fries to your order, thank you for ordering." />
            </node>
          </node>
          <node concept="2en0VO" id="IXFcyRS0jo" role="2en0VE">
            <property role="2en0VP" value="yes" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0jq" role="2en0VE">
            <property role="2en0VP" value="ano" />
          </node>
          <node concept="2envCr" id="IXFcyRS0jr" role="2en0Uq">
            <property role="2envD$" value="Clasic or made from sweet poatoes" />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRS0jb" role="2en0VE">
          <property role="2en0VP" value="beef " />
        </node>
        <node concept="2en0VO" id="IXFcyRS0jd" role="2en0VE">
          <property role="2en0VP" value="hovädz" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0jg" role="2en0VE">
          <property role="2en0VP" value="hovedz" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0jh" role="2en0VE">
          <property role="2en0VP" value="hovadz" />
        </node>
        <node concept="2envCr" id="IXFcyRS0jl" role="2en0Uq">
          <property role="2envD$" value="We have the best beef in town, would you like fries with that" />
        </node>
      </node>
      <node concept="2en0Ua" id="IXFcyRRMrM" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRRZ2s" role="2en0Ur">
          <node concept="2en0Ua" id="IXFcyRRZ2I" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRRZ2J" role="2en0VE">
              <property role="2en0VP" value="fanta" />
            </node>
            <node concept="2envCt" id="IXFcyRRZ2O" role="2en0Uq">
              <property role="2envCo" value="I'm adding fanta to your order, thank you for ordering." />
            </node>
          </node>
          <node concept="2en0Ua" id="IXFcyRRZ2A" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRRZ2B" role="2en0VE">
              <property role="2en0VP" value="coca" />
            </node>
            <node concept="2en0VO" id="IXFcyRRZ2D" role="2en0VE">
              <property role="2en0VP" value="cola" />
            </node>
            <node concept="2en0VO" id="IXFcyRRZ2E" role="2en0VE">
              <property role="2en0VP" value="kola" />
            </node>
            <node concept="2en0VO" id="IXFcyRRZ2F" role="2en0VE">
              <property role="2en0VP" value="kofola" />
            </node>
            <node concept="2envCt" id="IXFcyRRZ2G" role="2en0Uq">
              <property role="2envCo" value="Thank you for your order." />
            </node>
          </node>
          <node concept="2en0VO" id="IXFcyRRZ2t" role="2en0VE">
            <property role="2en0VP" value="sprite" />
          </node>
          <node concept="2en0VO" id="IXFcyRRZ2w" role="2en0VE">
            <property role="2en0VP" value="sprajt" />
          </node>
          <node concept="2envCr" id="IXFcyRRZ2$" role="2en0Uq">
            <property role="2envD$" value="Sorry but we are out of sprite. Would you like coca cola or fanta" />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRRMrU" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRRMrV" role="2en0VE">
            <property role="2en0VP" value="kola" />
          </node>
          <node concept="2en0VO" id="IXFcyRRMrX" role="2en0VE">
            <property role="2en0VP" value="coca cola" />
          </node>
          <node concept="2en0VO" id="IXFcyRRMrY" role="2en0VE">
            <property role="2en0VP" value="kofola" />
          </node>
          <node concept="2envCt" id="IXFcyRRMrZ" role="2en0Uq">
            <property role="2envCo" value="Allright I got your order you'll be called when ready." />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRRMrN" role="2en0VE">
          <property role="2en0VP" value="chicken" />
        </node>
        <node concept="2en0VO" id="IXFcyRRMrP" role="2en0VE">
          <property role="2en0VP" value="kura" />
        </node>
        <node concept="2envCr" id="IXFcyRS0je" role="2en0Uq">
          <property role="2envD$" value="Would you like any drink with that" />
        </node>
      </node>
      <node concept="2en0VO" id="IXFcyRRMrA" role="2en0VE">
        <property role="2en0VP" value="Burger" />
      </node>
      <node concept="2en0VO" id="IXFcyRRMrC" role="2en0VE">
        <property role="2en0VP" value="hamburger" />
      </node>
      <node concept="2en0VO" id="IXFcyRRMrD" role="2en0VE">
        <property role="2en0VP" value="smash" />
      </node>
      <node concept="2envCr" id="IXFcyRRMrH" role="2en0Uq">
        <property role="2envD$" value="What kind of burger would you like" />
      </node>
    </node>
    <node concept="2en0Ua" id="IXFcyRRMsA" role="2en0U9">
      <node concept="2en0Ua" id="IXFcyRS0iv" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRS0iH" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0iI" role="2en0VE">
            <property role="2en0VP" value="yes" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0iK" role="2en0VE">
            <property role="2en0VP" value="ano" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0iL" role="2en0VE">
            <property role="2en0VP" value="áno" />
          </node>
          <node concept="2envCt" id="IXFcyRS0iM" role="2en0Uq">
            <property role="2envCo" value="Im adding our special beef sandwich to your order." />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRS0iB" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0iC" role="2en0VE">
            <property role="2en0VP" value="no" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0iE" role="2en0VE">
            <property role="2en0VP" value="nie" />
          </node>
          <node concept="2envCr" id="IXFcyRS0iF" role="2en0Uq">
            <property role="2envD$" value="Would you like to add any drinks to your order" />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRS0j2" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0j3" role="2en0VE">
            <property role="2en0VP" value="coca" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0j5" role="2en0VE">
            <property role="2en0VP" value="cola" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0j6" role="2en0VE">
            <property role="2en0VP" value="kofola" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0j7" role="2en0VE">
            <property role="2en0VP" value="kola" />
          </node>
          <node concept="2envCt" id="IXFcyRS0j8" role="2en0Uq">
            <property role="2envCo" value="I have added coca cola to your order, thank you for ordering." />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRS0iX" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0iY" role="2en0VE">
            <property role="2en0VP" value="fanta" />
          </node>
          <node concept="2envCt" id="IXFcyRS0j0" role="2en0Uq">
            <property role="2envCo" value="I have added fanta to your order, thank you for ordering." />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRS0iR" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRS0iS" role="2en0VE">
            <property role="2en0VP" value="no" />
          </node>
          <node concept="2en0VO" id="IXFcyRS0iU" role="2en0VE">
            <property role="2en0VP" value="nie" />
          </node>
          <node concept="2envCt" id="IXFcyRS0iV" role="2en0Uq">
            <property role="2envCo" value="Allright, your sandwich will be right with you." />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRS0iw" role="2en0VE">
          <property role="2en0VP" value="beef" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0iy" role="2en0VE">
          <property role="2en0VP" value="hoväzd" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0iz" role="2en0VE">
          <property role="2en0VP" value="hovazd" />
        </node>
        <node concept="2en0VO" id="IXFcyRS0i$" role="2en0VE">
          <property role="2en0VP" value="hovedz" />
        </node>
        <node concept="2envCr" id="IXFcyRS0i_" role="2en0Uq">
          <property role="2envD$" value="We have a special with beef sandwich and our special sauce, would you like to try it" />
        </node>
      </node>
      <node concept="2en0Ua" id="IXFcyRRMsH" role="2en0Ur">
        <node concept="2en0Ua" id="IXFcyRRZ2W" role="2en0Ur">
          <node concept="2en0Ua" id="IXFcyRS0ib" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRS0ic" role="2en0VE">
              <property role="2en0VP" value="Honey" />
            </node>
            <node concept="2envCr" id="IXFcyRS0ig" role="2en0Uq">
              <property role="2envD$" value="So one chicken sandwich with honey" />
            </node>
          </node>
          <node concept="2en0Ua" id="IXFcyRS0io" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRS0ip" role="2en0VE">
              <property role="2en0VP" value="no" />
            </node>
            <node concept="2en0VO" id="IXFcyRS0ir" role="2en0VE">
              <property role="2en0VP" value="nie" />
            </node>
            <node concept="2envCt" id="IXFcyRS0is" role="2en0Uq">
              <property role="2envCo" value="Im sorry that I got your order wrong, could you repeat it please." />
            </node>
          </node>
          <node concept="2en0Ua" id="IXFcyRS0ii" role="2en0Ur">
            <node concept="2en0VO" id="IXFcyRS0ij" role="2en0VE">
              <property role="2en0VP" value="yes" />
            </node>
            <node concept="2en0VO" id="IXFcyRS0iu" role="2en0VE">
              <property role="2en0VP" value="ano" />
            </node>
            <node concept="2envCt" id="IXFcyRS0il" role="2en0Uq">
              <property role="2envCo" value="We'll get it to you right away." />
            </node>
          </node>
          <node concept="2en0VO" id="IXFcyRRZ2X" role="2en0VE">
            <property role="2en0VP" value="chili" />
          </node>
          <node concept="2envCr" id="IXFcyRS0i9" role="2en0Uq">
            <property role="2envD$" value="We are out of chilli sauce, would you like Honey or Ranch or neither" />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRRZ2Q" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRRZ2R" role="2en0VE">
            <property role="2en0VP" value="honey" />
          </node>
          <node concept="2envCt" id="IXFcyRRZ2U" role="2en0Uq">
            <property role="2envCo" value="So one chicken sanwich with honey sauce." />
          </node>
        </node>
        <node concept="2en0Ua" id="IXFcyRRMsO" role="2en0Ur">
          <node concept="2en0VO" id="IXFcyRRMsP" role="2en0VE">
            <property role="2en0VP" value="Ranch" />
          </node>
          <node concept="2envCt" id="IXFcyRRMsS" role="2en0Uq">
            <property role="2envCo" value="So one chicken sandwich with ranch sauce." />
          </node>
        </node>
        <node concept="2en0VO" id="IXFcyRRMsI" role="2en0VE">
          <property role="2en0VP" value="chicken" />
        </node>
        <node concept="2en0VO" id="IXFcyRRMsK" role="2en0VE">
          <property role="2en0VP" value="kura" />
        </node>
        <node concept="2envCr" id="IXFcyRRMsM" role="2en0Uq">
          <property role="2envD$" value="Would sauce would you like" />
        </node>
      </node>
      <node concept="2en0VO" id="IXFcyRRMsB" role="2en0VE">
        <property role="2en0VP" value="Sandwich" />
      </node>
      <node concept="2en0VO" id="IXFcyRRMsD" role="2en0VE">
        <property role="2en0VP" value="bageta" />
      </node>
      <node concept="2en0VO" id="IXFcyRRMsE" role="2en0VE">
        <property role="2en0VP" value="zemla" />
      </node>
      <node concept="2envCr" id="IXFcyRRMsF" role="2en0Uq">
        <property role="2envD$" value="What kind of sandwich would you like" />
      </node>
    </node>
    <node concept="2envCs" id="6GrBbmj6gQs" role="2gWFJ7">
      <node concept="2en0VO" id="2IUuwqLswwl" role="2gWFJ4">
        <property role="2en0VP" value="quit" />
      </node>
      <node concept="2en0VO" id="2IUuwqLswwm" role="2gWFJ4">
        <property role="2en0VP" value="end" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0lm" role="2gWFJ4">
        <property role="2en0VP" value="koniec" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0ln" role="2gWFJ4">
        <property role="2en0VP" value="skonči" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0lo" role="2gWFJ4">
        <property role="2en0VP" value="ukonči" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0lp" role="2gWFJ4">
        <property role="2en0VP" value="všetko" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0lq" role="2gWFJ4">
        <property role="2en0VP" value="nič viac" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0lr" role="2gWFJ4">
        <property role="2en0VP" value="nič" />
      </node>
      <node concept="2en0VO" id="IXFcyRS0ls" role="2gWFJ4">
        <property role="2en0VP" value="hotovo" />
      </node>
    </node>
  </node>
</model>

