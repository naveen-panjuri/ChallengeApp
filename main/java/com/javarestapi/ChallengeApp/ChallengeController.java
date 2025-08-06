
package com.javarestapi.ChallengeApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
@RestController
public class ChallengeController {

    List<Challenge> challengeList=new ArrayList<>();

    @GetMapping("/challenges")
    public List<Challenge> getChallengeList() {
        return challengeList;
    }
}