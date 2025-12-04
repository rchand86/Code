package com.code.program;

import java.util.Arrays;

public class MissingPositiveNo {
    public static void main(String[] args) {

        int[] arr = {2, -3, 4, 1, 1, 7};
        int n = arr.length;

        //1 - by sort
        Arrays.sort(arr);
        int res = 1;
        for(int i =0; i<n;i++){
            if(res == arr[i]){
                res++;
            }
            else if(arr[i] > res){
                break;
            }
        }
        System.out.println(res);

        //2 - Using Boolean.
        boolean[] miss = new boolean[n];
        for(int i=0; i<n;i++){
            if(arr[i] > 0 && arr[i] <= n){
                miss[arr[i]-1] = true;

            }
        }

        for(int i = 0;i<n;i++){
            if(!miss[i]){
                //return i+1;
            }
        }


    }


}
