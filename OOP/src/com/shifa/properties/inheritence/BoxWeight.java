package com.shifa.properties.inheritence;


public class BoxWeight extends Box{
    double weight;

    public BoxWeight() {
        this.weight = -1;
    }
//@Override
//static void greeting() {
//    System.out.println("Hey, I am in Box class. Greetings!");
//}

    BoxWeight(BoxWeight other) {
        super(other);
        weight = other.weight;
    }

    BoxWeight(double side, double weight) {
        super(side);
        this.weight = weight;
    }
    public BoxWeight(double l, double h, double w, double weight) {
        // used to initialise values present in parent class
        // System.out.println(super.weight);
        super(l,h,w);//what is this?call the parent class constructor
        // System.out.println(super.weight);
        this.weight = weight;
    }
}
