package com.nuist.test.test13;
/**/
public class Dog extends Animal{
    public void animal(){
        System.out.println("我是🐕");
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.animal();
    }
}
