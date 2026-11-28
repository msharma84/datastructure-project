package com.sort;

import java.util.Arrays;

/**
 *  https://www.youtube.com/watch?v=K1au0inlPdI&t=839s
 *
 *  Selection sort is an in-place comparison sorting algorithm that divides the array into a sorted left part and
 *  an unsorted right part, repeatedly finding the minimum element from the unsorted part and moving
 *  it to the front.
 *
 * arr = [64, 34, 25, 12, 22, 11, 90]
 * result = [11, 12, 22, 25, 34, 64, 90]
 * */
public class SelectionSort {

    public static void main(String[] args) {

        int [] arr = {64, 34, 25, 12, 22, 11, 90};
        SelectionSort selectionSort = new SelectionSort();
        int [] result = selectionSort.sort(arr);
        System.out.println(Arrays.toString(result));
    }

    private int [] sort(int [] arr){

        int len = arr.length;
        if(len ==0)
            return new int []{};

        // Move the boundary of the unsorted subarray one by one
        for(int i =0 ; i < len-1; i++){

            // Assume the current index holds the minimum element
            int minIndex = i;

            // Scan the remaining unsorted array to find the true minimum
            for(int j = i+1; j < len; j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first unsorted element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        return arr;
    }
}
