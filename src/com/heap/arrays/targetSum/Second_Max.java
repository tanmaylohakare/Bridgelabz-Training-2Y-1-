package com.heap.arrays.targetSum;


public class Second_Max {
public static int findMax(int arr[])
    {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
        return max;
    }
    public static int findSecondMax(int arr[])
    {
        int max=findMax(arr);
        for(int i=0;i<arr.length;i++) {
            if (arr[i] == max)
            {
                arr[i]=Integer.MIN_VALUE;
            }
        }
        int secondMax=findMax(arr);

        return secondMax;
    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,3,1};
        System.out.println("Maximum value in an array :- ");
        System.out.println(findMax(arr));
        System.out.println("Second maximum value :- ");
        System.out.println(findSecondMax(arr));
    }
}
