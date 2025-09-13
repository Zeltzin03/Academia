package com.academy.gatitos;

import org.springframework.stereotype.Component;

@Component("mestizo")
public class MestizoCat implements CatService{
    @Override
    public void makeSound(){
      System.out.println("Gato Callejero dice: Miau en denme algo de comer");
    }
}
