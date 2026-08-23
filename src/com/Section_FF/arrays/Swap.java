package com.Section_FF.arrays;

import java.util.Scanner;

public class Swap {
    public static void swap(int arr[],int a,int b)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+ " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of your array :- ");
        int size=sc.nextInt();

        int arr[]=new int[size];
        System.out.println("Enter the elements in the array :- ");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("\nBefore Swap :- ");
        display(arr);

        swap(arr,1,5);

        System.out.println("\nAfter Swap :- ");
        display(arr);

    }
}
