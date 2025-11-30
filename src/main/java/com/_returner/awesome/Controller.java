package com._returner.awesome;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;



@RestController
@RequestMapping("/418")
public class Controller{

    @RequestMapping
    public ResponseEntity<HttpStatus> returnteapot() {
        return ResponseEntity.status(418).build();
    }
	
}
