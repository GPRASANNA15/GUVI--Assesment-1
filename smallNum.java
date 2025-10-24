package code;
import java.io.*;
import java.util.Scanner;

public class smallNum {
    public static void main(String args[]){
        int a, b, c;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the Three Values:");
        a=in.nextInt();
        b=in.nextInt();
        c=in.nextInt();
        if(a<b &&a<c)

        {
            System.out.println(a+" is smaller");
        }
        else if(b<a &&b<c)

        {
            System.out.println(b+" is Smaller");
        }
        else
        {
            System.out.println(c+" is Smaller");
        }
    }

}

