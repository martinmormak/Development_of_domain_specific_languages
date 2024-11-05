package org.core;

import java.util.ArrayList;
import java.util.List;

public class TriggerResponseMapper {

    private final Response triggerResponse;
    private final List<TriggerResponseMapper> triggerResponseMapperList = new ArrayList<>();
    private final List<String> keywordList = new ArrayList<>();

    public TriggerResponseMapper(Response response, String keyword) {
        this.triggerResponse = response;
        this.keywordList.add(keyword);
    }

    public TriggerResponseMapper(Response response, List<String> keywordList) {
        this.triggerResponse = response;
        this.keywordList.addAll(keywordList);
    }

    public void getResponse(){
        triggerResponse.activateResponse();
    }

    public ActionType getActionType() {
        return triggerResponse.getActionType();
    }


    public void addMapper(TriggerResponseMapper triggerResponseMapper){
        this.triggerResponseMapperList.add(triggerResponseMapper);
    }

    public List<TriggerResponseMapper> getTriggerResponseMapperList(){
        return this.triggerResponseMapperList;
    }

    public List<String> getKeywordList(){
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
