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
public class Pattern48 {
    public static void main(String[] args) {
        int k = 5, l = 0, m, n = 1;
        for (int i = 1; i <= 9; i++) {
            for (int j = l; j > 0; j--) {
                System.out.print(" ");
            }
            m = n;
            for (int j = 0; j < k; j++) {
                System.out.print(m++ + " ");
            }
            if (i >= 5) {
                k++;
                l--;
                n--;
            } else {
                k--;
                l++;
                n++;
            }
            System.out.println();
        }
    }
}
