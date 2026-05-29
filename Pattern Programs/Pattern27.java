/*
ABCDE
FGHIJ
KLMNO
PQRST
UVWXY
*/
public class Pattern27 {
    public static void main(String[] args) {
        char k = 'A';
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(k++);
            }
            System.out.println();
        }
    }
}
