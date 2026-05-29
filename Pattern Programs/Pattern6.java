/*
   *
  ***
 *****
*******
*/
public class Pattern6 {
    public static void main(String[] args) {
        int c = 1;
        for (int i = 4; i > 0; i--) {
            for (int j = i - 1; j > 0; j--) {
                System.out.print(" ");
            }
            for (int k = 0; k < c; k++) {
                System.out.print("*");
            }
            System.out.println();
            c = c + 2;
        }
    }
}
