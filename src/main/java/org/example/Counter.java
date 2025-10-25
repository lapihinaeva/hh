package org.example;

public class Counter {
    static int count = 0;
    public Counter(){
        count = count + 1;
    }
}

public class static void main(String[] args){
    Counter number1 = new Counter();
    Counter number2 = new Counter();
    Counter number3 = new Counter();
    Counter number4 = new Counter();

    System.out.println(Counter.count);
}
