package com.heap.arrays;

import java.util.Scanner;

public class Frequency {

    public static int [] frequency(int arr[])
    {
        int freq[]=new int[100001];

        for(int i=0;i< arr.length;i++)
        {
            freq[arr[i]]++;
        }
        return freq;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array :- ");
        int size=sc.nextInt();
        System.out.println("Enter the element of the array :- ");
        int arr[]=new int[size];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]= sc.nextInt();
        }
        int freq[]=frequency(arr);
        System.out.println("Enter the queries :- ");
        int query= sc.nextInt();
        while (query>0)
        {
            System.out.println("Enter the Searching number :- ");
            int search= sc.nextInt();
            if(freq[search]>0)
            {
                System.out.println("Yes");
            }
            else
            {
                System.out.println("NO");
            }

            query--;
        }
    }
}
