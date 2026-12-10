package basics.patternprinting;

import java.util.Scanner;

public class ZeroOnetraingle {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter no. of colomn :");
            int n = sc.nextInt();
            int a = n;
            for (int i = 0; i <= n; i++) {
                for (int j = 0; j <=i; j++) {
                    if((i+j)%2==0)
                        System.out.print(1 +" ");
                    else
                        System.out.print(0+" ");
                }
                System.out.println();
            }
        }
    }


