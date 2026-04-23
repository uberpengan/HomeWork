package com.nuist.test.test17;

public class Son extends Person{
    String name = "里哈";

    public Son(){
        super();
    }

    public Son(String name){
        super();
    }

    @Override
    public void show(){
        System.out.println(super.name);
        super.show();
    }

    public static void main(String[] args) {
        Son s = new Son();
        s.show();
    }
}
