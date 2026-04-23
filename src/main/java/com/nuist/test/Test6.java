package com.nuist.test;

/*演示构造函数重载
 **/
public class Test6 {
    String name = "李明" ;
    int age = 19;
    public Test6(){

    }

    public Test6(String name,int age){
        this.name = name;
        this.age = age;
    }

    public  Test6(String name){
        this.name = name;
    }
}
