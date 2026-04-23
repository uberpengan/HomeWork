package com.nuist.test;

/*创建一个类,定义一些属性,定义一个show方法,
在show方法,通过调用show方法显式属性的值
**/
public class Test5 {
    String name = "李明" ;
    int age = 19;

    public Test5(){

    }

    public Test5(String name,int age){
        this.name = name;
        this.age = age;
    }
    public void show(){
        System.out.println("name:"+name);
        System.out.println("age:"+age);
    }

    public static void main(String[] args) {
        Test5 t = new Test5();
        t.show();
    }
}
