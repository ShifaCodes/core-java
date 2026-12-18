package com.shifa.singleton;

import com.shifa.access.A;

public class Main {
    public static void main(String[] args) {
        Singleton obj = Singleton.getInstance();

        Singleton obj2 = Singleton.getInstance();
        Singleton obj3 = Singleton.getInstance();

        //all 3 ref variables are pointing to just one object

        A a = new A(10, "Shifa"  );
        a.getNum();
       //  int n = a.num;

    }
}
