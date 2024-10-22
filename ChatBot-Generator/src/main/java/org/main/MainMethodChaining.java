package org.main;

import org.builder.methodchaining.MethodChainingBuilder;

import static org.builder.methodchaining.MethodChainingBuilder.*;

public class MainMethodChaining {
    public static void main(String[] args) {

            chatbot().
                name("Vladko Rusnack").
                welcome_message("*EARRAPE DO MIKROFONU*").
                goodbye_message("Asi si pojdem este citat").
                no_response_message("The fuuuuuck did you just say?").
                trigger(1, "hi").
               response("Hello").
            exit_chatbot("quit").
            activate();


    }


}
