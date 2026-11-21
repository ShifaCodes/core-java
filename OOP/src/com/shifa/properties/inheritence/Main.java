package com.shifa.properties.inheritence;

public class Main {
    public static void main() {
  Box box1 = new Box(4.6, 7.9, 9.9);
        box1.getL();
       Box box2 = new Box(box1);
   // System.out.println(box1.l + " " + box1.w + " " + box1.h);

    //BoxWeight box3 = new BoxWeight();
    //BoxWeight box4 = new BoxWeight(2, 3, 4, 8 );
      //  System.out.println(box3.h + " " + box3.weight);

       // Box box5 = new BoxWeight(2, 3, 4, 8);
        //System.out.println(box5.w);
        //there are many variable in both parent and child classes
        //you are given access to variables taht are in the reference type i.e BoxWeight
        //hence u should have access to wieght variable
        //this also means , that the ones u are trying to access should be initialisd
        // but here , when the obj itself is of type parent class how will u call the constructor of child class
        // this is why error
       // BoxWeight box6 = new Box(2, 3, 4);
        //System.out.println(box6;

    //Box.greeting();

        //static method can be inheritted but cannot be override
    BoxWeight box = new BoxWeight();
    box.greeting();
    }
}
