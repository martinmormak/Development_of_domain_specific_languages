package org.main;

import java.util.ArrayList;
import java.util.List;

public class Trigger {

    private final Response triggerResponse;
    private final List<Trigger> triggerList = new ArrayList<>();
    private final List<String> keywordList = new ArrayList<>();

    public Trigger(Response response, String keyword) {
        this.triggerResponse = response;
        this.keywordList.add(keyword);
    }

    public Trigger(Response response, List<String> keywordList) {
        this.triggerResponse = response;
        this.keywordList.addAll(keywordList);
    }

    public void getResponse(){
        triggerResponse.activateResponse();
    }

    public ActionType getActionType() {
        return triggerResponse.getActionType();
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

    public List<String> getTriggerSequenceList(){
        return this.keywordList;
    }

    public boolean matchesSequence(String sequence){
        if(keywordList.isEmpty()) return false;
        sequence = sequence.toLowerCase();

        for(String keyword : keywordList){
            if(sequence.contains(keyword.toLowerCase())) return true;
        }

        return false;
    }

}
