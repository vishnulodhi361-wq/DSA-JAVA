package basics.patternprinting;

import java.util.Scanner;

public class fliptraingle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of row : ");
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j<n+1-i; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
/* int n = sc.nextInt();
int a = n;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j<a; j++) {
                System.out.print(" * ");
            }
            a--;
            System.out.println();
        }
    }*/