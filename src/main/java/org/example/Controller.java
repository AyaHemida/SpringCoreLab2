package org.example;

import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Controller
public class Controller {
    private Service service;

    public Controller(Service service){
        this.service = service;
        System.out.println("hello from controller");
    }
}
