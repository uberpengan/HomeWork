package com.nuist.test;

/**演示String和StringBuffer StringBuilder的区别
 */
public class Test20 {
    
        public static void testStringBuilder(int n){
            StringBuilder sb = new StringBuilder();
            long start = System.nanoTime();
            for (int i = 0; i < n; i++) {
                sb.append("a");
            }
            long end = System.nanoTime();
            System.out.println("StringBuilder花费的时间为:"+(end-start));
        }
        
        public static void testStringBuffer(int n){
            StringBuffer sb = new StringBuffer();
            long start = System.nanoTime();
            for (int i = 0; i < n;i++){
                sb.append("a");
            }
            long end = System.nanoTime();
            System.out.println("StringBuffer花费的时间为:"+(end - start));
        }

    public static void testString(int n){
        String s = "";
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            s += "a";
        }
        long end = System.nanoTime();
        System.out.println("String花费的时间为:"+(end-start));
    }

    public static void main(String[] args) {
        testString(1000000);
        testStringBuffer(1000000);
        testStringBuilder(1000000);
    }


}


