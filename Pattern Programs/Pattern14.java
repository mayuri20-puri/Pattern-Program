/*
 15151
 24242
 33333
 42424
 51515
*/
public class Pattern14 {
    public static void main(String[] args) {
        int k = 1, l = 5;
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j < 6; j++) {
                if (j % 2 == 0) {
                    System.out.print(l);
                } else {
                    System.out.print(k);
                }
            }
            System.out.println();
            k++;
            l--;
        }
    }
}
