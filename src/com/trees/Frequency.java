package com.trees;

import java.util.Scanner;

public class Frequency {
   public static int [] frequencyArray(int arr[])
   {
       int freq[]=new int[100002];

       for(int i=0;i<arr.length;i++)
       {
           freq[arr[i]]++;
       }

       return freq;
   }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the Array :- ");
        int size=sc.nextInt();
        System.out.println("Enter the Elements in an Array :- ");
        int arr[]=new int[size];

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }

        int freq[]=frequencyArray(arr);

        System.out.println("Enter the Number of queries :- ");
        int query=sc.nextInt();

        while (query>0)
        {
            int search=sc.nextInt();
            if(freq[search]>0)
            {
                System.out.println("Yes");
            }
            else {
                System.out.println("No");
            }
        }

    }
}
