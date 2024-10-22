package org.main;

import org.builder.functionsequence.FunctionSequenceException;

import static org.builder.functionsequence.FunctionSequenceBuilder.*;

public class MainFunctionSequence {
    public static void main(String[] args) throws FunctionSequenceException {
        chatBot("chatbot");

//        trigger(0, "a", "b");
//        response("response1");
//            trigger(1, "c");
//            response("response2");
//                trigger(2, "d");
//                response("response3");
//                trigger("e");
//                response("response4");
//            trigger(1, "f");
//            response("response5");
//        trigger(0, "g");
//        response("response6");

        trigger(0, "joke");
        response("Here is a good one. Do you know how NASA organizes a party? They planet.");
            trigger(1, "dog");
            response("Why do dogs run in circles? Because it would be hard for them to run in squares.");

        trigger(0, "book");
        response("Here is a list of recommended books: <list of books>");
            trigger(1, "flight");
            response("Here is a list of scheduled flights from nearest airports: <list of flights>");
                trigger(2, "new york");
                response("Here is a list of scheduled flights from nearest airports to New York: <list of flights>");
            trigger(1, "hotel");
            response("Here are available hotels in this area: <list of hotels>");
                trigger(2, "frankfurt");
                response("Here are available hotels in Frankfurt: <list of hotels>");
            trigger(1, "history");
            response("Here are some recommended history books: <list of books>");
            trigger(1, "fantasy");
            response("Here are some recommended fantasy books: <list of books>");

        trigger(0, "game");
        response("What kind of game do you wanna play?");
            trigger(1, "board");
            response("These board games have been popular recently: <list of games>");
            trigger(1, "video");
            response("How about one of these games? <list of games>");

        quit("quit");

        initializeChatBot();
    }
}
