package com.heap.arrays.targetSum;

import java.util.Scanner;

public class PairSum {
    public static int pairSum(int[] arr, int target)
    {
        int n=arr.length;
        int ans=0;

        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]+arr[j]==target)
                {
                    ans++;
                }
            }
        }
        return ans;
    }
    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array :- ");
        int size=sc.nextInt();
        int arr[]=new int [size];
        System.out.println("Enter the Elements :- ");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("These are the Elements present in the array :- ");
        display(arr);
        System.out.println("\nEnter the target :- ");
        int target=sc.nextInt();
        System.out.println(pairSum(arr,target));
        System.out.println("hii");

    }
}
