/*
1 2 3 4 5
 2 3 4 5
  3 4 5
   4 5 
    5
   4 5
  3 4 5
 2 3 4 5
1 2 3 4 5 
*/
public class Pattern48_code {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = i; j > 0; j--) {
                System.out.print(" ");
            }
            for (int k = i; k < 5; k++) {
                System.out.print(k + 1 + " ");
            }
            System.out.println();
        }
        for (int i = 4; i > 0; i--) {
            for (int j = i - 1; j > 0; j--) {
                System.out.print(" ");
            }
            for (int k = i; k <= 5; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}
