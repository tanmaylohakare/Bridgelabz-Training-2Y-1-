package com.heap.arrays.targetSum;

import java.util.Arrays;

public class Product_Except_Self {

    public static int[] productAfterSelf(int nums[])
    {
       int n=nums.length;

       int left[]=new int[n];
       int right[]=new int[n];

       left[0]=1;
       for(int i=1;i<nums.length;i++)
       {
           left[i]=left[i-1]*nums[i-1];
       }

       right[n-1]=1;

       for(int j=n-2;j>-1;j--)
       {
           right[j]=right[j+1]*nums[j+1];
       }
       int result[]=new int[n];
       for(int i=0;i<nums.length;i++)
       {
           result[i]=right[i]*left[i];
       }
       return result;
    }

    public static void main(String[] args) {
        int nums[]={2,1,3,4};

        System.out.println(Arrays.toString(productAfterSelf(nums)));
    }
}
