package com.code.thread;

public class PrinterThread {

    private boolean isOdd = true;

    public synchronized void printOdd(int number) throws InterruptedException {
        while(!isOdd){
            wait();
        }
        System.out.println(Thread.currentThread().getName()+" - "+number);
        isOdd = false;
        notify();
    }

    public synchronized void printEven(int number) throws InterruptedException {
        while(isOdd){
            wait();
        }
        System.out.println(Thread.currentThread().getName()+" - "+number);
        isOdd = true;
        notify();
    }

    //class evenOdd
    //implements Runnable
    //start, end, isEven
    //set start, end, isEven in cons
    //@override run
   // for start to end
    // if isEven && i%2 == 0
    //print no with Thread.currentThread.name
    //else if !isEven && i%2 !=0
    //print no with Thread.currentThread.name

    //Main
    //Thread even = new Thread(new eveOdd(start=1,end=10,true),"Even Thread")
    //Thread even = new Thread(new eveOdd(start=1,end=10,false)"Odd Thread")

}
