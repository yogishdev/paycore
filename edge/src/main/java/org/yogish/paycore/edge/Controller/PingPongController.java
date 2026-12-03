package org.yogish.paycore.edge.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PingPongController {



    @PostMapping("/ping")
    public String ping(){
        return "Pong";
    }

    @GetMapping("/hellow")
    public String hellow(){
        return "Hello World";
    }
}
