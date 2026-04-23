package com.nuist.test;

import com.nuist.test.test13.Animal;
import com.nuist.test.test13.Dog;

/**演示运行时异常和检查异常*/
public class Test19 {
    public static void main(String[] args)throws Exception {

        int[] arr = {1,2};
        System.out.println(arr[5]);

        Dog dog = new Dog();

        try {
            dog = new Dog();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
