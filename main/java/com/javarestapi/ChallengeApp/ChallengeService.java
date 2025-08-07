package com.javarestapi.ChallengeApp;

import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class ChallengeService {

    List<Challenge> challengeList=new ArrayList<>();
    private  long nextId=1L;
    public ChallengeService(){
    }

    public List<Challenge> getChallengeList() {
        return challengeList;
    }
    public boolean addChallenge(Challenge challenge){

        if(challenge!=null){
            challenge.setId(nextId++);
            challengeList.add(challenge);
            return true;
        }
        return false;
    }

    public Challenge getChallenge(String month) {
        for(Challenge challenge:challengeList){
            if(challenge.getMonth().equalsIgnoreCase(month)){
                return challenge;
            }
        }
        return null;
    }
}
