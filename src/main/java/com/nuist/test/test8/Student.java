package com.nuist.test.test8;

/*创建一个类,定义一些属性,
在另一个类中使用set/get方法调用属性
**/
public class Student {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
