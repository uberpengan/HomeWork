package com.nuist.test;

/*演示数组的动态初始化和静态初始化、并演示它的特性
 **/
public class Test3 {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2};
        int[] arr2 = new int[2];
        arr2[0] = 1;
        arr2[1] = 15;


        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i]);
        }

        for (int i = 0;i < arr2.length;i++){
            System.out.println(arr2[i]);
        }

    }
}
