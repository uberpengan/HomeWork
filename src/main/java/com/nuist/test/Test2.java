package com.nuist.test;

/**
* 演示基本数据类型转换(强制转换、隐式转换)*/
public class Test2 {
    public static void main(String[] args) {

        float f = 1.2f;
        double d = f;
        int i = 2;
        long l = i;
        byte b = 2;
        short s = b;
        System.out.println(d);
        System.out.println(l);
        System.out.println(s);

        double d2 = 3;
        int i2 = (int)d2;
        long l2 = 23;
        int i3 = (int)l2;
        System.out.println(i2);
        System.out.println(l2);

    }
}
