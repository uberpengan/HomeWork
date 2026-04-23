package com.nuist.test;

/**演示instanceof的用法  */
import com.nuist.test.test13.Animal;
import com.nuist.test.test13.Dog;

public class Test18 {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Dog dog = new Dog();
        Animal a = new Dog();

        System.out.println(animal instanceof Animal);
        System.out.println(dog instanceof Animal);
        System.out.println(a instanceof Dog);

    }
}
