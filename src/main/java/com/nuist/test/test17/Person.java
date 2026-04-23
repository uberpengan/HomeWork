package com.nuist.test.test17;

public class Person {
        String name = "梨花";
        public Person(){

            System.out.println("父类无参构造");
        }
        public Person(String name){
            this.name = name;
            System.out.println("父类有参");
        }

        public void show(){
            System.out.println("父类方法");
        }
}
