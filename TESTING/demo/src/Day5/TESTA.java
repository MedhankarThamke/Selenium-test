package Day5;

import java.util.Arrays;
import java.util.Scanner;

public class TESTA {
    public static void main(String args[]) {
        int[] a = { 1, 2, 3, 10000, 5 };
        System.out.println(Arrays.toString(a));// to print the array

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));

        // taking imput from user

        Scanner sc = new Scanner(System.in);
        int takeInt = sc.nextInt();

        System.out.println(takeInt);
        sc.close();
    }
}
