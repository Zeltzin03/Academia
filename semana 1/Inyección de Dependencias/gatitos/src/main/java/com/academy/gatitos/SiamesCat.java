package com.academy.gatitos;

import org.springframework.stereotype.Component;

@Component("Siames")
public class SiamesCat implements CatService{
    @Override
    public void makeSound(){
        System.out.println("Gato siamés dice: Miau en esponjoso");
    }
}
