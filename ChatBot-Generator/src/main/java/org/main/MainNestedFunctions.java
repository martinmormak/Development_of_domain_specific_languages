package org.main;

import java.util.Arrays;
import java.util.List;

import static org.builder.nestedfunctions.NestedFunctionsBuilder.*;

public class MainNestedFunctions {
    public static void main(String[] args) {

        chatBot("NestedFunctionsBot",
            welcomeMessage("Welcome to Nested Functions Bot"),
            goodbyeMessage("See you next time!"),
            noResponseMessage("Unfortunately, there are no results"),

    trigger("joke",
            response("Here is a good one. Do you know how NASA organizes a party? They planet."),
        trigger("dog",
                response("Why do dogs run in circles? Because it would be hard for them to run in squares.")
                )
            ),
            trigger("book",
            response("Here is a list of recommended books: <list of books>"),
        trigger("flight",
                response("Here is a list of scheduled flights from nearest airports: <list of flights>"),
            trigger("new york",
                    response("Here is a list of scheduled flights from nearest airports to New York: <list of flights>")
                    )
                ),
                trigger("hotel",
                    response("Here are available hotels in this area: <list of hotels>"),
                trigger("frankfurt",
                        response("Here are available hotels in Frankfurt: <list of hotels>")
                    )
                ),
                trigger("history",
                response("Here are some recommended history books: <list of books>")
                ),
                trigger("fantasy",
                response("Here are some recommended fantasy books: <list of books>")
                )
            ),
            trigger("game",
            response("What kind of game do you wanna play?"),
        trigger("board",
                response("These board games have been popular recently: <list of games>")
                ),
                trigger("video",
                response("How about one of these games? <list of games>")
                )
            ),
            trigger("quit",
            response("Goodbye", "QUIT")
            )
        );

        activateChatbot();
    }
}
