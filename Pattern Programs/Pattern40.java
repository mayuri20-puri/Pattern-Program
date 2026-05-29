/*
1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
*/
public class Pattern40 {
    public static void main(String[] args) {
        int k;
        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) {
                k = 0;
            } else {
                k = 1;
            }
            for (int j = 0; j < i; j++) {
                System.out.print(k + " ");
                if (k == 1) {
                    k--;
                } else {
                    k++;
                }
            }
            System.out.println();
        }
    }
}
