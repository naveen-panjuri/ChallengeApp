
package com.javarestapi.ChallengeApp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

/**
 * In Spring, the @RestController annotation is a specialized annotation used to build RESTful web services.
 * Its primary purpose is to simplify the process of creating controllers that return data directly,
 * rather than returning a view (like an HTML page).
 * Simplified RESTful API Development: It's specifically designed for creating RESTful APIs where the client
 * (e.g., a front-end application, a mobile app, or another service) expects to receive raw data in a format like JSON.
 */
@RestController
public class ChallengeController {
private ChallengeService challengeService;


    public ChallengeController(ChallengeService challengeService){
    this.challengeService=challengeService;

    }

    /**
     * @GetMapping is a Spring annotation used to map HTTP GET requests to specific handler methods in a controller.
     * It's a specialized version of the @RequestMapping(method = RequestMethod.GET) annotation,
     * making your code cleaner and more readable.
     *How it Works
     * When you apply @GetMapping to a method, you tell Spring to execute that method
     * whenever a client sends an HTTP GET request to the specified URL path.
     * The path is provided as a parameter to the annotation.
     */
    @GetMapping("/challenges")
    public List<Challenge> getChallengeList() {
        return challengeService.challengeList;
    }

    /**
     * @PostMapping is a Spring annotation used to map HTTP POST requests to specific handler methods in a controller.
     * It's a convenient, specialized version of @RequestMapping(method = RequestMethod.POST),
     * designed to make your code more concise and readable when building RESTful APIs.
     *How it Works
     * When you annotate a method with @PostMapping, you're telling Spring that this method should be executed
     * whenever a client sends an HTTP POST request to the specified URL path.
     * POST requests are typically used to create new resources on the server or to submit data to be processed.
     *
     */
    /**
     *
     * @RequestBody is a Spring annotation used to bind the HTTP request body to a method parameter in a controller.
     * Essentially, it tells Spring to take the data sent by the client in the body of a request (usually in JSON or XML format)
     * and automatically convert it into a Java object.
     *
     * How It Works
     * When a client sends a request with a body (e.g., a POST or PUT request), the data is typically a text-based format like JSON.
     * Spring, using an appropriate HttpMessageConverter (like Jackson for JSON), deserializes this text and
     * populates a Java object with the data.
     */

    @PostMapping("/challenges")
    public String addChallenge(@RequestBody Challenge challenge){
       boolean isChallengeAdded=  challengeService.challengeList.add(challenge);
        if(isChallengeAdded){
            return "Challenge added successfully...";
        }
        return "Challenge not added....";
    }

}