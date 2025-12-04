package com.code;

public class LRUMain {
    public static void main(String[] args) {

        LRUCache<Integer,String> lru = new LRUCache<>(3);
        lru.put(1,"a");
        lru.put(2,"b");
        lru.put(3,"c");
        System.out.println(lru);
        lru.get(1);
        System.out.println(lru);
        lru.put(4,"d");
        System.out.println(lru);

    }
}
