package org.example.testspring.controller;

import org.example.testspring.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController // diese Annotation führt unser Kontroller aus.
@RequestMapping("/api/hello")//unterPfad
public class HelloController {

    @GetMapping //wenn wir etwas getting wollen, nutzen GetMapping
    public String sayHello(){//dise methode erreichbar unter "/api/hello"
        return "HalloWellt";
    }
    //@GetMapping(/second) //wenn wir etwas getting wollen
    //public String sayHello2(){ //dise methode erreichbar unter"/api/hello/second"
    //    return sayHello2();
    //}

    @PostMapping
    public String privatValue(@RequestBody Student value){// @RequestBody das bedeutet dass es im Student-Body-Anfrage stekt/gucken soll
        return "Hey "+ value.firstName() +" "+ value.lastName();
    }

    @GetMapping("/{id}")//Pfad Variable oder unterPfad
    public String privatValue(@PathVariable String id){
        return "Hello your ID is: "+ id;
    }

    @GetMapping("/search")
    public String printquery(@RequestParam String query){
        return "query ist: "+ query;
    }
}
