package com.javarestapi.ChallengeApp;

import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class ChallengeService {
    List<Challenge> challengeList=new ArrayList<>();
    public ChallengeService(){
        Challenge challenge=new Challenge(1l,"August","Start SpringBoot");
        challengeList.add(challenge);
    }

    public List<Challenge> getChallengeList() {
        return challengeList;
    }
    public boolean addChallenge(Challenge challenge){
        if(challenge!=null){
            challengeList.add(challenge);
            return true;
        }
        return false;
    }
}
