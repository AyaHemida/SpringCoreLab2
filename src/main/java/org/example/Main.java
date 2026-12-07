package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        Repository repo = context.getBean(Repository.class);
        repo.sentMessage();
    }
}
