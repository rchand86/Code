package com.code;

public class MainStack {
    public static void main(String[] args) {
        MyStack myStack = new MyStack(5);
        myStack.push(10);
        myStack.push(11);
        myStack.push(12);


        System.out.println("Top element: " + myStack.peek()); // 30
        System.out.println("Popped: " + myStack.pop());       // 30
        System.out.println("Is empty? " + myStack.isEmpty()); // false

    }
}
