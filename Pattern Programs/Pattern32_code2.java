/*
*****************
*  user_string  *
*****************
*/

import java.util.Scanner;

public class Pattern32_code2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Something You Want.....!!!");
        String s = new String();
        s = sc.nextLine();
        for (int i = 0; i < 3; i++) {
            System.out.println();
            for (int j = 0; j < s.length() + 4; j++) {
                if (i == 0 || i == 2 || j == 0 || j == (s.length() + 3)) {
                    System.out.print("*");
                } else {
                    if (j == 1 || j == (s.length() + 2)) {
                        System.out.print(" ");
                    } else {
                        System.out.print(s.charAt(j - 2));
                    }
                }
            }
        }
        sc.close();
    }
}
