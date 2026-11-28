package com.practise;

import java.util.Arrays;

public class SortArray {

    public static void main(String[] args) {

        int [] arr = {1,0,1,0,1,0,0,1};
        int [] result = SortArray.sort(arr);
        System.out.println(Arrays.toString(result));
    }

    private static int [] sort(int [] arr){

        int len = arr.length;
        if(len ==0)
            return null;

        int onePointer =0;
        int temp = 0;
        for(int zeroPointer =0; zeroPointer < len; zeroPointer++){
            if(arr[zeroPointer] == 0){
                temp = arr[zeroPointer];
                arr[zeroPointer] = arr[onePointer];
                arr[onePointer] = temp;
                onePointer++;
            }
        }
        return arr;
    }
}
