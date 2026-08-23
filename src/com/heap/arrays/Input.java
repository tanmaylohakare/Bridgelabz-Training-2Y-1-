package com.heap.arrays;

import java.util.Scanner;

public class Input
{

    public static void displayArray(int arr[])
    {
        System.out.println("Elements present in an array :- ");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void swap(int arr[],int a,int b)
    {
        System.out.println("\nSwaping the element");
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

        displayArray(arr);
    }

    public static void maxElement(int arr[])
    {
        System.out.println("\nMaximum element present in an array :- ");
       int max=arr[0];
       for(int i=0;i<arr.length;i++)
       {
           if(arr[i ]>max)
           {
            arr[i]=max;
           }
       }
        System.out.println(max);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of the Arrays :- ");
        int n=sc.nextInt();

        int arr[]=new int [n];
        System.out.println("Enter the Elements in an Array :- ");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }

        displayArray(arr);

        swap(arr,0,1);

        maxElement(arr);

    }

}
