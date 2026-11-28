package com.arrays;

/**
 * Find a pair with the given sum in an array
 *
 * Given an unsorted integer array, find pairs with the given sum in it.
 *
 * nums = [8, 7, 2, 5, 3, 1]
 * target = 10
 *
 * output = [{2,8}, {3,7}]
 * */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindPairs {

    public static void main(String[] args) {

        int[] nums = { 8, 7, 2, 5, 3, 1 };
        int target = 10;

        FindPairs findPairs = new FindPairs();
        List<Pair> list = findPairs.pairs(nums,target);
        System.out.println(list);
    }

    private List<Pair> pairs(int []arr, int target){

        int len = arr.length;
        if(len ==0)
            return null;

        List<Pair> pairList = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();

        for(int i =0; i< len; i++){
            int diff = target - arr[i];
            if(map.containsKey(diff)){
                pairList.add(new Pair(diff,arr[i]));
            }
            map.put(arr[i],arr[i]);
        }
        return pairList;
    }
}

class Pair{

    private final int firstElement;
    private final int secondElement;

    public Pair(int secondElement, int firstElement) {
        this.secondElement = secondElement;
        this.firstElement = firstElement;
    }

    public int getFirstElement() {
        return firstElement;
    }

    public int getSecondElement() {
        return secondElement;
    }

    @Override
    public String toString() {
        return "{"+ firstElement + "," + secondElement +"}";
    }
}
