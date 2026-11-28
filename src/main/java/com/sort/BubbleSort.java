package com.sort;

import java.util.Arrays;

/**
 * https://www.youtube.com/watch?v=K1au0inlPdI&t=839s
 *
 * Bubble sort is a simple sorting algorithm that repeatedly steps through an array, compares adjacent elements,
 * and swaps them if they are in the wrong order
 *
 * arr = [64, 34, 25, 12, 22, 11, 90]
 * result = [11, 12, 22, 25, 34, 64, 90]
 *
 * Time Complexity = O(n2)
 *
 * */
public class BubbleSort {

    public static void main(String[] args) {

        int [] arr = {64, 34, 25, 12, 22, 11, 90};
        BubbleSort bubbleSort = new BubbleSort();
        int [] result = bubbleSort.sort(arr);
        System.out.println(Arrays.toString(result));
    }

    private int [] sort(int [] arr){

        int len = arr.length;

        if(len ==0){
            return new int[]{};
        }
        // Outer loop controls the number of passes
        for(int i =0; i < len-1; i++){

            // Inner loop compares adjacent unsorted elements
            for(int j =0; j<len-i-1; j++){
                if(arr[j] > arr[j+1]){
                    // Swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] =arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }
}
