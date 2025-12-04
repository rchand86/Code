package com.code.program;

import java.util.Arrays;

public class Rotate {

    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};
        int d = 3;
        int n = arr.length;
        // 1-
        for(int i=0; i<d;i++){
            int a = arr[0];
            for(int j=0;j<n-1;j++){
                arr[j] = arr[j+1];
            }
            arr[n-1] = a;
        }

        //2 -
        d = d%n;
        reverse(arr,0,d-1);
        reverse(arr,d,n-1);
        reverse(arr,0,n-1);


        System.out.println(Arrays.toString(arr));
    }

    private static void reverse(int[] a, int start, int end){
        while(start < end){
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;

        }
    }
}
