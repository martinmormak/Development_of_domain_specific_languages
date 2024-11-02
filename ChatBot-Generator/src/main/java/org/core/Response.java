package org.core;

public class Response {

    private final ActionType action;
    private final String responseText;

    public Response(String responseText, String action) {
        this.responseText = responseText;

        if(action.equals("print")) this.action = ActionType.PRINT;
        else this.action = ActionType.valueOf(action);

    }

    public Response( String responseText,ActionType action) {
        this.action = action;
        this.responseText = responseText;
    }

    public Response(ActionType action) {
        if(action != ActionType.QUIT) throw new IllegalArgumentException("Invalid action");
        this.action = action;
        this.responseText = "";
    }

    public void activateResponse(){
        if(action != ActionType.QUIT) System.out.println(responseText);
    }

    public ActionType getActionType() {
        return action;
    }

    @Override
    public String toString() {
        return this.responseText;
    }
}
