package basics.patternprinting;

import java.util.*;
public class numberpattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no. of row : ");
        int row = sc.nextInt();
        System.out.println("enter no. of colomn :");
        int col = sc.nextInt();
        for( int i = 1; i<=row; i++){
            for(int j =0; j<=col; j++){
                System.out.print(i+ " "); // try i
            }
            System.out.println();
        }

    }
}

