package com.SectionAM;

public class Swap {

    public static void swap(int a,int b)
    {
        int temp=a;
        a=b;
        b=temp;

        System.out.println("a :"+a+" b :"+ b );
    }

    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println("Before Swap :- ");
        System.out.println("a :- "+a+" b :- "+b);
        System.out.println("After Swap :- ");
        swap(a,b);
    }

}
