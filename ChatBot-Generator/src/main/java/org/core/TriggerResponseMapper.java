package org.core;

import org.exceptions.DialogBotException;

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

    public Response getResponseObject(){
        return triggerResponse;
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

    public void validate(){

        // Check if keyword list contains at least 1 keyword
        if(this.keywordList.isEmpty()) throw new DialogBotException("Keyword list is empty");

        // Check if keyword list doesn't contain empty keywords
        for(String keyword : keywordList){
            if (keyword.trim().isEmpty()) throw new DialogBotException("Keyword list contains empty word");
        }

        // Check if there is an existing response
        if (triggerResponse == null) throw new DialogBotException("No mapped response for trigger " + this.keywordList.get(0) );

        // Validate all nested triggerResponseMappers
        for (TriggerResponseMapper triggerResponseMapper : triggerResponseMapperList) {
            triggerResponseMapper.validate();
        }

        triggerResponse.validte();
    }

}
