/*
     *
    * *
   *   *
  *     *
 *       *
  *     *
   *   *
    * *
     *

*/
public class Pattern51 {
    public static void main(String[] args) {
        int k = 5, m = 1;
        for (int i = 0; i < 9; i++) {
            for (int j = k; j > 0; j--) {
                System.out.print(" ");
            }
            for (int j = 0; j < m; j++) {
                if (((i == 2 || i == 6) && (j == 1)) || ((i == 3 || i == 5) && (j == 1 || j == 2))
                        || (i == 4 && (j == 1 || j == 2 || j == 3))) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            if (i >= 4) {
                k++;
                m--;
            } else {
                k--;
                m++;
            }
            System.out.println();
        }
    }
}
