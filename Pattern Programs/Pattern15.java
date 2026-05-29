/*
 12345
 67891
 23456
 78912
 34567
*/
public class Pattern15 {
    public static void main(String[] args) {
        int k = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(k);
                if (k == 9) {
                    k = 0;
                }
                k++;
            }
            System.out.println();
        }
    }
}
