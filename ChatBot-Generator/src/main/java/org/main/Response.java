package org.main;

public class Response {

    private final ActionType action;
    private final String responseText;

    public Response(String responseText, String action) {
        this.responseText = responseText;

        if(action.equals("print")) this.action = ActionType.PRINT;
        else this.action = ActionType.valueOf(action);

    }

    public Response(ActionType action, String responseText) {
        this.action = action;
        this.responseText = responseText;
    }

    public void activateResponse(){
        if(action.equals(ActionType.PRINT)) System.out.println(responseText);
    }

    public ActionType getActionType() {
        return action;
    }

    @Override
    public String toString() {
        return this.responseText;
    }
}
