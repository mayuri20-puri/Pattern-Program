/*
*****
 ****
  ***
   **
    *
*/
public class Pattern4 {
    public static void main(String[] args) {
        int c = 0;
        for (int i = 5; i > 0; i--) {
            c++;
            for (int j = i; j > 0; j--) {
                System.out.print("*");
            }
            System.out.println();
            for (int k = 0; k < c; k++) {
                System.out.print(" ");
            }
        }
    }

}
