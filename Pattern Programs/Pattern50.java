/*
 * * * * *
  *     *
   *   *
    * *
     *
*/
public class Pattern50 {
    public static void main(String[] args) {
        for (int i = 5; i > 0; i--) {
            for (int j = 5; j > i; j--) {
                System.out.print(" ");
            }
            for (int k = 0; k < i; k++) {
                if ((i == 4 && (k == 1 || k == 2)) || (i == 3 && k == 1)) {
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
