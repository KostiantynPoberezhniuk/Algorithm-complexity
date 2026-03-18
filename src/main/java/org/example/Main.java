package org.example;

import org.example.dp.DynamicProgramming;
import org.example.iteration.Iteration;
import org.example.recursive.Recursive;

public class Main {
    public static void main(String[] args) {

        int n = 6;
        for (int i = 0; i <= n; i++) {
            //iteration
            System.out.println("F(" + i + ") = " + Iteration.bubbleSort(i));

            //recursion
            System.out.println("F(" + i + ") = " + Recursive.recursFib(i));

            //dynamicProgramming
            System.out.println("F(" + i + ") = " + DynamicProgramming.dynamicProgFib(i));


        }


    }
}