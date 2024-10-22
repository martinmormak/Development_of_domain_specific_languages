package org.main;

import org.builder.methodchaining.MethodChainingBuilder;

import static org.builder.methodchaining.MethodChainingBuilder.*;

public class MainMethodChaining {
    public static void main(String[] args) {

        /*
        * TODO:
        *  1. Change depth to start from 0 instead of 1
        *  2. Add the option to inherit depth level from previous trigger
        * */

            MethodChainingBuilder bot = chatbot().
                name("MethodChainingBuilderBot").
                welcome_message("Welcome to MethodChainingBuilderBot!").
                goodbye_message("Have a good day!").
                no_response_message("Cannot provide an answer to this specific question at this time.").

                trigger(1, "joke").
                    response("Here is a good one. Do you know how NASA organizes a party? They planet.").

                    trigger(2,"dog").
                        response("Why do dogs run in circles? Because it would be hard for them to run in squares.").

                trigger(1, "book").
                    response("Here is a list of recommended books: <list of books>").

                    trigger(2, "flight").
                        response("Here is a list of scheduled flights from nearest airports: <list of flights>").

                        trigger(3, "new york").
                            response("Here is a list of scheduled flights from nearest airports to New York: <list of flights>").

                    trigger(2, "hotel").
                        response("Here are available hotels in this area: <list of hotels>").

                        trigger(3, "frankfurt").
                            response("Here are available hotels in Frankfurt: <list of hotels>").

                    trigger(2, "history").
                        response("Here are some recommended history books: <list of books>").

                    trigger(2,"fantasy").
                        response("Here are some recommended fantasy books: <list of books>").

                trigger(1, "game").
                    response("What kind of game do you wanna play?").

                    trigger(2, "board").
                        response("These board games have been popular recently: <list of games>").

                    trigger(2,"video").
                        response("How about one of these games? <list of games>").
                exit_chatbot("quit","end").
                get();

            bot.activate();
    }


}
