package org.example;

public class MathUtils{
    public static int add(int a, int b) {
        return a + b;
    }
}

public class main (String[] args){
    int result = MathUtils.add(1,2);
    System.out.println(result);
}
