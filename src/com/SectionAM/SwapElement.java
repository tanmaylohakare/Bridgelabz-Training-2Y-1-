package com.SectionAM;

public class SwapElement {

    public static void swapElement(int arr[],int a,int b)
    {
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        System.out.println("Before Swap :- ");
        display(arr);
        System.out.println("\nAfter Swap :- ");
        swapElement(arr,0,4);
        display(arr);
    }

}
