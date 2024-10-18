package org.main;

import java.util.ArrayList;
import java.util.List;

public class Trigger {

    private final Response triggerResponse;
    private final List<Trigger> triggerList = new ArrayList<>();
    private final String triggerSequence;

    public Trigger(Response response, String triggerSequence) {
        this.triggerResponse = response;
        this.triggerSequence = triggerSequence;
    }

    public void getResponse(){
        triggerResponse.activateResponse();
    }

    public void addTrigger(Trigger trigger){
        this.triggerList.add(trigger);
    }

    public Trigger getTrigger(int idx){
        if(this.triggerList.size() > idx) return this.triggerList.get(idx);
        return null;
    }

    public List<Trigger> getTriggerList(){
        return this.triggerList;
    }

    public String getTriggerSequence(){
        return this.triggerSequence;
    }

}
