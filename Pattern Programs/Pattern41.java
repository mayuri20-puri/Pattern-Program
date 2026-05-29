/*
      1
    2 1 2
  3 2 1 2 3
4 3 2 1 2 3 4
*/
public class Pattern41 {
    public static void main(String[] args) {
        int l = 1, m;
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j < 4; j++) {
                System.out.print("  ");
            }
            m = i;
            for (int k = 0; k < l; k++) {
                System.out.print(m + " ");
                if (k >= (l / 2)) {
                    m++;
                } else {
                    m--;
                }
            }
            System.out.println();
            l += 2;
        }
    }
}
