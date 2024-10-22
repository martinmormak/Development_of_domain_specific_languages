package org.builder;

import org.main.DialogChatbot;
import org.main.Trigger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FunctionSequenceBuilder {
    final private DialogChatbot dialogChatbot;

    final private List<Trigger> triggerList;

    final private List<String> keywordsList;

    FunctionSequenceBuilder(DialogChatbot dialogChatbot) {
        this.dialogChatbot = dialogChatbot;

        this.triggerList = new ArrayList<>();
        this.keywordsList = new ArrayList<>();
    }

    public void trigger(String... keywords) {
        this.keywordsList.clear();
        Collections.addAll(this.keywordsList, keywords);
    }

    public void response(String responseText) {
        //this.triggerList.add(new Trigger(responseText, this.keywordsList));

    }


}


/*

trigger('a', 'b');
response('response1');
    nested_trigger('c');
    response('response2');
        nested_trigger('d');
        response('response3');
    trigger('d');
    response('response4');
trigger('z');
response('response5')

 */