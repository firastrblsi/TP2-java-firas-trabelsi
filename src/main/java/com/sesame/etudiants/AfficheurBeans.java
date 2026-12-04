package com.sesame.etudiants;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class AfficheurBeans implements CommandLineRunner {

    private final ApplicationContext context;

    public AfficheurBeans(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        for (String beanName : context.getBeanDefinitionNames()) {
            if (beanName.toLowerCase().contains("etudiant")) {
                System.out.println(beanName);
            }
        }
    }
}
