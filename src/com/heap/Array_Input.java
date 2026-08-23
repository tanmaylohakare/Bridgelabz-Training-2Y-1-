package com.heap;

import java.util.Scanner;

public class Array_Input {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size Of Array :- ");
        int n=sc.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<n;i++)
        {
         arr[i]=sc.nextInt();
        }
        System.out.println("Display the array ;- ");
        display(arr);

        System.out.println("Maximum Element present in an array :- ");


    }

    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+" ");
        }
    }


}
