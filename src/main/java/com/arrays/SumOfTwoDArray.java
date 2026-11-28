package com.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * https://www.youtube.com/watch?v=XE-f4jKCsak
 *
 * Print sum of 2D array row wise
 * arr[][] = {{1,2,3},{4,5,6},{7,8,9}}
 * output = [6,15,24]
 *
 * */
public class SumOfTwoDArray {

    public static void main(String[] args) {

        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};

        List<Integer> result = new ArrayList<>();
        int m = arr.length;
        int n = arr[0].length;

        for(int row =0; row < m; row++){

            int sum =0;
            for(int col=0; col < n; col++){
                int value = arr[row][col];
                sum += value;
            }
            result.add(sum);
        }
        System.out.println(result);
    }
}
