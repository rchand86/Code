package com.code.program;

public class matrix90Rotate {
    public static void main(String[] args) {
        int[][] mat = {
                {11, 15, 19},
                {14, 20, 21},
                {30, 34, 43}
        };

        int n = mat.length;
        int[][] res = new int[n][n];

        // here rows become cols so i will be j in new matrix
        // and n-j-1 will give the rows
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                res[n - j - 1][i] = mat[i][j];
            }
        }

        // Print the rotated matrix
        for (int[] row : res) {
            for (int x : row) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
