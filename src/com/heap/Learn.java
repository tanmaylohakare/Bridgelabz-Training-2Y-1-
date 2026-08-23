package com.heap;

import java.util.ArrayList;
import java.util.Arrays;

public class Learn {

    public static void main(String[] args) {

        ArrayList<Integer> list=new ArrayList<>();
        list.add(1);//0
        list.add(2);//1
        list.add(3);//2
        list.add(4);//3
        list.add(5);//4

        System.out.println("Before Adding :- "+list);
        list.add(3,40);
        System.out.println("After Adding :- "+list);


        int target[]=new int[list.size()];

        for(int i=0;i<list.size();i++)
        {
            target[i]=list.get(i);
        }

        System.out.println(Arrays.toString(target));



    }
}
