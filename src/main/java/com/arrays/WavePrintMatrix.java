package com.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 *https://www.youtube.com/watch?v=XE-f4jKCsak
 *
 * Print output in wave pattern
 * [][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}}
 *
 * Output : [1, 5, 9, 13, 14, 10, 6, 2, 3, 7, 11, 15, 16, 12, 8, 4]
 * */
public class WavePrintMatrix {

    public static void main(String[] args) {

        int [][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};

        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> result = new ArrayList<>();

        for(int col =0; col < n; col++){
            if(col % 2 == 1){
                for(int row = m-1; row >=0; row--){
                    result.add(matrix[row][col]);
                }
            }else {
                for(int row = 0; row < n; row++){
                    result.add(matrix[row][col]);
                }
            }
        }
        System.out.println(result);
    }
}
