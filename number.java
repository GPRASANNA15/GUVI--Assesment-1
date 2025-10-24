package code;

import java.io.*;
import java.util.*;
class number
{
    public static void main(String args[])
    {
        int n=10;
//using for loop to print 10 to 50
        System.out.println("For loop:");
        for(int i=10;i<=50;i++)
        {
            System.out.println(i);
        }
        System.out.println("While Loop:");
//using while loop to print from 10 to 50
        while(n<=50)
        {
            System.out.println(n);
            n++;
        }
    }
}