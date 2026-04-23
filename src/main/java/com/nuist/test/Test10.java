package com.nuist.test;

/**创建一个类,定义一个求和的方法,并调用*/
public class Test10 {
    public int calcalate(int a,int b){
        return a + b;
    }

    public static void main(String[] args) {
        Test10 t = new Test10();

        System.out.println("求和："+t.calcalate(23,14));
    }
}
