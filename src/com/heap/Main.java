package com.heap;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int arr[]=new int[5];

        System.out.println(arr);
        arr[0]=0;
        arr[1]=11;
        arr[2]=1;
        arr[3]=3;
        arr[4]=4;

        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);

        int other[]=arr;
        other[1]=-9;

        System.out.println(other[1]);

        System.out.println("value updated :- ");
        System.out.println(Arrays.toString(arr));


    }
}
