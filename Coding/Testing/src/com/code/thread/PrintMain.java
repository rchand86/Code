package com.code.thread;

public class PrintMain {
    public static void main(String[] args) {

        PrinterThread print = new PrinterThread();
        int max = 10;

        Thread odd = new Thread( () -> {
            for(int i=1; i<=max; i+=2){
                try {
                    print.printOdd(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        },"Odd Thread");

        Thread even = new Thread( () -> {
           for(int i = 2;i<=max;i+=2){
               try {
                   print.printEven(i);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
           }
        }, "Even Thread");

        odd.start();
        even.start();
    }
}
