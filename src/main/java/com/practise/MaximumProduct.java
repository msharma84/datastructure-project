package com.practise;

/**
 *  Find the maximum product of two integers in an array
 *  Given an integer array, find the maximum product of two integers in it.
 *
 *  arr = {-10, -3, 5, 6, -2}
 *  result = (-10, -3) or (5, 6)
 * */
public class MaximumProduct {

    public static void main(String[] args) {

        int [] arr = {-10, -3, 5, 6, -2};
        findMaximumProduct(arr);
    }

    private static void findMaximumProduct(int [] arr){

        int len = arr.length;;
        if(len < 2)
            System.out.println("No answer");


        int max = Integer.MIN_VALUE;
        int max1 = 0;
        int max2 = 0;

        for(int i=0; i < len-1; i++){
            for(int j =i+1; j < len; j++)
            {
                int product = arr[i] * arr[j];
                if(max < product){
                    max = product;
                    max1 = i;
                    max2 = j;
                }
            }
        }
        System.out.println("{"+arr[max1]+","+arr[max2]+"}");
    }
}
