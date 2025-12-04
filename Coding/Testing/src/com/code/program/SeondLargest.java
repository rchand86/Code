package com.code.program;

import java.util.Arrays;
import java.util.Collections;

public class SeondLargest {
    public static void main(String[] args) {
        int[] arr = { 12, 35, 1, 10, 34, 1 };

        int large = -1;
        int second = -1;

        for(int i=0; i<arr.length;i++){
            if(arr[i] > large){
                second = large;
                large = arr[i];
            }
            else if(arr[i] < large && arr[i] > second){
                second = arr[i];
            }
        }

        System.out.println(second);
        int a = Arrays.stream(arr).boxed().sorted(Collections.reverseOrder()).toList().get(1);
        System.out.println(a);
    }
}
