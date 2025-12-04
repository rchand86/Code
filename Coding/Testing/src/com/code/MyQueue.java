package com.code;

public class MyQueue {
    int[] queue;
    int front = 0, rear = 0, size;
    public MyQueue(int size){
        this.size = size;
        queue = new int[size];
    }

    public void enQueue(int value){
        if(rear == size){
            System.out.println("Full");
            return;
        }
        queue[rear++] = value;
    }

    public int deQueue(){
        if(rear == front){
            System.out.println("Empty");
            return -1;
        }
        return queue[front++];
    }

    public int peek(){
        if(rear == front){
            System.out.println("Empty");
            return -1;
        }
        return queue[front];
    }
}
