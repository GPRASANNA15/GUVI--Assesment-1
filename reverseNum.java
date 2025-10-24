package code;

import java.util.Scanner;

public class reverseNum
{
    public static void main(String args[]){
        int n,rev=0;
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the Number:");//Getting Input using scanner
        n=in.nextInt();
        String n1=String.valueOf(n);
        int len=n1.length();
        String rev_num="";
        for(int i=0;i<len;i++)
        {
            rev=n%10;
            n=n/10;
            rev_num+=String.valueOf(rev);
        }
        int res=Integer.valueOf(rev_num);
        System.out.println("the reverse of the given Number:"+res);
    }
}
