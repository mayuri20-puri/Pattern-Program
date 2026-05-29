/*
10101
01010
10101
01010
10101 
*/
public class Pattern16_code2 {
    public static void main(String[] args) {
        int k = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(k);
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
