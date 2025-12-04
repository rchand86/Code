package com.code;

public class MyStack {

    private int[] stack;
    private int top;
    private int capacity;

    public MyStack(int size){
        this.top = -1;
        this.capacity = size;
        this.stack = new int[size];
    }

    public void push(int value){
        if(top == capacity-1){
            System.out.println("Overflow");
            return;
        }
        stack[++top] = value;
    }

    //remove and get first
    public int pop(){
        if(top==-1){
            System.out.println("Stack Empty");
            return -1;
        }
        return stack[top--];
    }

    //get top element
    public int peek(){
        if(top ==-1){
            System.out.println("Stack Empty");
            return -1;
        }
        return stack[top];
    }

    public boolean isEmpty(){
        return top == -1;
    }

    public boolean isFull(){
        return top == capacity-1;
    }

}
