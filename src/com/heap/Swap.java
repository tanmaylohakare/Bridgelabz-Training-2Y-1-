package com.heap;

public class Swap {
    public static void main(String[] args) {
        int arr[]={10,20,7,3,2};
        System.out.println("Before Swap :- ");
        display(arr);
        swap(arr,0,1);
        System.out.println("\nAfter swap :- ");
        display(arr);

        System.out.println("\nMaximum Element in an Array :- ");
        findMax(arr);
    }

    public static void swap(int arr[],int a,int b)
    {
        int temp=arr[a];
       arr[a] =arr[b];
        arr[b]=temp;
    }

    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    public static void findMax(int arr[])
    {
        int max=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
            arr[i]=max;
            }
        }

        System.out.println(max);
    }


}
