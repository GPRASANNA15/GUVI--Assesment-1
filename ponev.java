package code;
import java.util.Scanner;

public class ponev {
    public static void main(String args[])
    {
        int n;
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the number to check positive or negative");
        n=in.nextInt();
        String s=Integer.toString(n);
        if(s.startsWith("-")){
            System.out.println((int)(Math.random()*1000));
        }
        else {
            System.out.println("It is positive number");
        }


    }
}
