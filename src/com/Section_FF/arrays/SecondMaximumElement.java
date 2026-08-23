package com.Section_FF.arrays;

import java.util.Scanner;

public class SecondMaximumElement {

   public static int maxElement(int arr[])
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
   public static int secondMax(int arr[])
   {
       int max=maxElement(arr);
       for(int i=0;i<arr.length;i++)
       {
           if(arr[i]==max)
           {
               arr[i]=Integer.MIN_VALUE;
           }
       }
       int secondMax=maxElement(arr);

       return secondMax;
   }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

    }

}
