package org.example;

import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Service
public class Service {
    private Repository repo;

    @Autowired
    public void setRepo(Repository repo){
        this.repo = repo;
    }

    public void getMessage(){
        repo.sentMessage();
    }
}
