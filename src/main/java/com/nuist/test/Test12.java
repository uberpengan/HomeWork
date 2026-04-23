package com.nuist.test;

/**演示方法重载并调用*/
public class Test12 {
    String name = "梨花";
    int age = 19;

    public void show(String name,int age){

    }

    public void show(String name){

    }

    public static void main(String[] args) {
        Test12 t = new Test12();
        t.show("李明",23);
        t.show("哈哈");
    }
}
