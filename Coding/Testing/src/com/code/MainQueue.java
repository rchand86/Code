package com.code;

public class MainQueue {

    public static void main(String[] args) {
        MyQueue queue = new MyQueue(3);

        queue.enQueue(3);
        queue.enQueue(4);
        queue.enQueue(5);


        System.out.println(queue.deQueue()); // 3
        System.out.println(queue.peek());    // 4


    }

}
