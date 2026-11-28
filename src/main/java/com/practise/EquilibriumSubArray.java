package com.practise;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

/**
 * Find equilibrium index of an array
 *
 * For an array A consisting n elements, index i is an equilibrium index if the sum of elements of
 * subarray A[0…i-1] is equal to the sum of elements of subarray A[i+1…n-1]. i.e.
 *
 * (A[0] + A[1] + … + A[i-1]) = (A[i+1] + A[i+2] + … + A[n-1]), where 0 < i < n-1
 *
 * Similarly, 0 is an equilibrium index if A[1] + A[2] + … + A[n-1] sums to 0 and n-1 is an equilibrium
 * index if A[0] + A[1] + … + A[n-2] sums to 0.
 *
 * input = {0, -3, 5, -4, -2, 3, 1, 0}
 * output = [7, 3, 0]
 * */
public class EquilibriumSubArray {

    public static void main(String[] args) {

        int [] arr = {0, -3, 5, -4, -2, 3, 1, 0};

        int total = IntStream.of(arr).sum();
        int right =0;

        List<Integer> indices = new ArrayList<>();

        for(int i = arr.length-1; i >=0 ; i--){
            if(right == total - (arr[i]+right)){
                indices.add(i);
            }
            right += arr[i];
        }
        System.out.println(indices);
    }
}
