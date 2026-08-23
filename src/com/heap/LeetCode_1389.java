package com.heap;

public class LeetCode_1389 {
    public static int[] createTargetArray(int[] nums, int[] index) {

        int[] target = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {

            int pos = index[i];

            for (int j = i; j > pos; j--) {
                swap(target, j, j - 1);
            }

            target[pos] = nums[i];
        }

        return target;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }    public static void display(int nums[])
    {
        for(int i=0;i<nums.length;i++)
        {
            System.out.print(nums[i]+" ");
        }
    }


    public static void main(String[] args) {
        int nums[]={10,20,30,40,50};

        int index[]={0,1,2,2,1};

        int target[]=createTargetArray(nums,index);

        display(nums);
    }
}
