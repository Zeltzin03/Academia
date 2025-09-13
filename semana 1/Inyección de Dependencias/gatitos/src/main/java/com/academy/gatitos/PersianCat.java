package com.academy.gatitos;

import org.springframework.stereotype.Component;

@Component("persian")
public class PersianCat implements CatService{
    @Override
    public void makeSound(){
        System.out.println("Gato Persa dice: Miau en elegante");
    }
}
