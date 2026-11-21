package com.shifa.properties.polymorphism;

public class Circle extends Shapes{


    //this will run when obj of circle is created
    //hence it is overriding the parent method
    @Override//this is called anotation
    void area() {
        System.out.println("Area is pie * r * r");
    }
}
