package com.shifa.properties.polymorphism;

public class ObjectPrint {
    int num;

    public ObjectPrint(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "ObjectPrint{" +
                "num=" + num +
                '}';
    }

    public static void main() {
        ObjectPrint obj = new ObjectPrint(54);
        System.out.println(obj);

    }
}
