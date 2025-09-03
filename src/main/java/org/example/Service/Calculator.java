package org.example.Service;

public class Calculator {

    public static int addTwo(int a, int b)
    {
   return a+b;
    }

    public static int productTwo(int a , int b)
    {
        return a*b;
    }

    public static double divideTwo(int a, int b)
    {
        return a/b;
    }

    public static int sumAnyNo(int...number)
    {
        int sum=0;
        for(int n : number)
        {
            sum= sum+n;
        }
        return sum;
    }

}
