package com.heap.arrays;

public class Reverse {

    public static void dispaly(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void reverseArray(int arr[])
    {
        int i=0;
        int j=arr.length-1;
        while(i<j)
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {

        int arr[]={23,43,21,24,53,22};
        System.out.println("Element present in an array :- ");
        dispaly(arr);
        System.out.println("\nReverse the array :- ");
        reverseArray(arr);
        dispaly(arr);

        System.out.println("\nReverse the in an given range");
        int i=1;
        int j=4;
        reverseRange(arr,i,j);
        dispaly(arr);

    }
    public static void reverseRange(int arr[],int i,int j)
    {
        while (i<j)
        {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
}
