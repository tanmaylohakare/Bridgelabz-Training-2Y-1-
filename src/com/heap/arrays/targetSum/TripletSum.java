package com.heap.arrays.targetSum;

public class TripletSum {

    public static int tripletSum(int arr[],int target)
    {
        int countTriplet=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                for(int k=j+1;k<arr.length;k++)
                {
                    if(arr[i]+arr[j]+arr[k]==target)
                    {
                        countTriplet++;
                    }
                }
            }
        }
        return countTriplet;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int target=27;

        System.out.println(tripletSum(arr,target));


    }
}
