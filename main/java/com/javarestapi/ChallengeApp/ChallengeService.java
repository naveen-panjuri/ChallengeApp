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

    public boolean updateChallene(Long id, Challenge updatedChallenge) {
        for(Challenge challenge:challengeList){
            if(id.equals(challenge.getId())){
                challenge.setMonth(updatedChallenge.getMonth());
                challenge.setDescription(updatedChallenge.getDescription());
                return true;
            }
        }
        return false;
    }

    public boolean deleteChallenge(Long id) {
       return challengeList.removeIf((challenge)->id.equals(challenge.getId()));
    }
}
