package com.academy.gatitos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CatController {

    private final CatService catService;

    // Usamos @Qualifier para elegir qué gato inyectar
    @Autowired
    public CatController(@Qualifier("mestizo") CatService catService) {
        this.catService = catService;
    }

    public void letCatSpeak() {
        catService.makeSound();
    }
}