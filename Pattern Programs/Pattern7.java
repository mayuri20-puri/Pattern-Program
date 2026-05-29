/*
    *
   **
  ***
 ****
*****
*/
public class Pattern7 {
    public static void main(String[] args) {
        int c = 1;
        for (int i = 5; i > 0; i--) {
            for (int j = i - 1; j > 0; j--) {
                System.out.print(" ");
            }
            for (int k = c; k > 0; k--) {
                System.out.print("*");
            }
            System.out.println();
            c++;
        }
    }
}
