package com.academy.gatitos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CatRunner implements CommandLineRunner {

    private final CatController catController;

    public CatRunner(CatController catController) {
        this.catController = catController;
    }

    @Override
    public void run(String... args) {
        catController.letCatSpeak();
    }
}