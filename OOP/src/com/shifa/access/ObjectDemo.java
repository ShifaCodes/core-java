package com.shifa.access;

public class ObjectDemo {
    int num;

    public ObjectDemo(int num) {
        this.num = num;
    }
//already covered these 2
    @Override
    public String toString() {
        return super.toString();
    }
// not supported in version 9
//    @Override
//    protected void finalize() throws Throwable {
//       super.finalize();
//    }


// we will go in details of how to create it in hashmap lecture
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) {
    ObjectDemo obj = new ObjectDemo(34);
        System.out.println(obj.hashCode());

    }
}
