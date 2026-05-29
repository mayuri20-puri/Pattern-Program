/*
*******
 *****
  ***
   *
*/
public class Pattern5 {
    public static void main(String[] args) {
        int c = 7;
        for (int i = 0; i < 4; i++) {
            for (int j = c; j > 0; j--) {
                System.out.print("*");
            }
            System.out.println();
            for (int k = 0; k <= i; k++) {
                System.out.print(" ");
            }
            c = c - 2;
        }
    }
}
