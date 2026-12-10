package Ifelse;

import java.util.*;
public class profitloss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter cost price");
        int cp = sc.nextInt();
        System.out.println("enter sell price");
        int sp = sc.nextInt();
        if(cp<sp){
            System.out.println("profit");
        } else if (cp>sp) {
            System.out.println("loss");
        }
        else
            System.out.println("no profit no loss");

    }


}
