package org.main;

import org.builder.functionsequence.FunctionSequenceException;

import static org.builder.functionsequence.FunctionSequenceBuilder.*;

public class MainFunctionSequence {
    public static void main(String[] args) throws FunctionSequenceException {
        chatbot("chatbot");

        trigger(0, "a", "b");
        response("response1");
            trigger(1, "c");
            response("response2");
                trigger(2, "d");
                response("response3");
                trigger("e");
                response("response4");
            trigger(1, "f");
            response("response5");
        trigger(0, "g");
        response("response5");
    }
}
