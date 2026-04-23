package com.nuist.test;

/*使用2种方式遍历数组并输出到控制台
 **/
public class Test4 {
    public static void main(String[] args) {
        int[] arr = new int[] {12,1,23,3,41,31};
        for(int i = 0;i < arr.length;i++){
            System.out.println(arr[i]);
        }
        for (int a : arr){
            System.out.println(a);
        }
    }

}
