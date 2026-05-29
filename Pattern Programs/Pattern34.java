/*
 * * * * * *
 *         *
 *         *
 *         *
 *         *
 * * * * * *
*/
public class Pattern34 {
    public static void main(String[] args) {
        for (int i = 0; i < 6; i++) {
            for (int j = 1; j <= 11; j++) {
                if (i == 0 || i == 5 || j == 1 || j == 11) {
                    if (j % 2 == 0) {
                        System.out.print(" ");
                    } else {
                        System.out.print("*");
                    }
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
