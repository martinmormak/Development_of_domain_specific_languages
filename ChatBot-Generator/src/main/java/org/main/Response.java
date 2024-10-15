package org.main;

public class Response {

    private final String action;
    private final String responseText;

    public Response(String responseText, String action) {
        this.responseText = responseText;
        this.action = action;
    }



    public void activateResponse(){
        if(action.equals("print")) System.out.println(responseText);
    }
    @Override
    public String toString() {
        return this.responseText;
    }
}
