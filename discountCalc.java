package code;

import java.util.Scanner;

public class discountCalc {
    public static void main(String args[]){
        int amount,discount;
        Scanner in=new Scanner(System.in);
        System.out.println("enter the Amount:");
        amount=in.nextInt();
        if(amount>500 && amount<1000){
            discount=amount*10/100;
            amount-=discount;
        }
        else if(amount>1000){
            discount=amount*20/100;
            amount-=discount;
        }
        System.out.println("The Final Price:"+amount);
    }
}
