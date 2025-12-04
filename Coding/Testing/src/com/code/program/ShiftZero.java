package com.code.program;

import java.util.Arrays;

public class ShiftZero {
    public static void main(String[] args) {

        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};
        int n = arr.length;
        int[] arr1 = new int[n];

        //1 - with new array
        int j =0;
        for(int i=0;i<n;i++){
            if(arr[i] != 0){
                arr1[j] = arr[i];
                j++;
            }
        }
        System.out.println(Arrays.toString(arr1));

        //2 - on same array O(n) time and O(1) Space
        int count =0;
        for(int i=0;i<n;i++){
            if(arr[i] != 0){
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;
                count++;
            }
        }
        System.out.println(Arrays.toString(arr));


    }
}
