package in.kuru.securityTry.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecController
{
    @GetMapping("/hi")
    public String getHi(){
        return "hi world";
    }

    @GetMapping("/hello")
    public String getHello(){
        return "hello world";
    }

    @GetMapping("/hey")
    public String getHey(){
        return "hey world";
    }
}
