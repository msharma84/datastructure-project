package com.arrays;

/**
 * https://www.youtube.com/watch?v=1EK1D1b9mB8
 *
 * Kadane's Algorithm finds the maximum sum of a contiguous subarray within a one-dimensional array
 * of numbers in O(n) time and O(1) space.
 *
 * arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * result = 6
 *
 * Time Complexity = O(n)
 *
 * */
public class KandaneAlgorithm {

    public static void main(String[] args) {

        int [] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        KandaneAlgorithm kAlgo = new KandaneAlgorithm();
        int returnValue = kAlgo.maxSubArray(arr);
        System.out.println(returnValue);
    }

    private int maxSubArray(int [] arr){

        int size = arr.length;
        if(size == 0)
            return -1;

        int sum =0;
        int maxValue = Integer.MIN_VALUE;
        for(int i =0; i < size; i++){
            // Step 1 : create sum
            sum = sum + arr[i];

            // Step 2 : Update maxValue
            maxValue = Math.max(maxValue,sum);

            // Step 3 : If sum less than zero, update the sum to zero
            if(sum < 0)
                sum =0;
        }
        return maxValue;
    }
}
