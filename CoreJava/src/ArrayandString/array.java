package ArrayandString;

import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int sum[][] = new int[3][3];
        int sub[][] = new int[3][3];

        int i, j;

        System.out.println("Enter elements of Matrix A:");
        for(i = 0; i < a.length; i++) {
            for(j = 0; j < a[i].length; j++) {
                System.out.print("Enter [" + i + "][" + j + "]: ");
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of Matrix B:");
        for(i = 0; i < b.length; i++) {
            for(j = 0; j < b[i].length; j++) {
                System.out.print("Enter [" + i + "][" + j + "]: ");
                b[i][j] = sc.nextInt();
            }
        }

        for(i = 0; i < a.length; i++) {
            for(j = 0; j < a[i].length; j++) {
                sum[i][j] = a[i][j] + b[i][j];
                sub[i][j] = a[i][j] - b[i][j];
            }
        }

        System.out.println("\nMatrix Addition:");
        for(i = 0; i < sum.length; i++) {
            for(j = 0; j < sum[i].length; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println(); 
        }

        System.out.println("\nMatrix Subtraction:");
        for(i = 0; i < sub.length; i++) {
            for(j = 0; j < sub[i].length; j++) {
                System.out.print(sub[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}