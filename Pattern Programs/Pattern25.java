/*
AEAEA
BDBDB
CCCCC
DBDBD
EAEAE
*/
public class Pattern25 {
    public static void main(String[] args) {
        char k = 'A', l = 'E';
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (j == 1 || j == 3) {
                    System.out.print(l);
                } else {
                    System.out.print(k);
                }
            }
            System.out.println();
            l--;
            k++;
        }
    }
}
