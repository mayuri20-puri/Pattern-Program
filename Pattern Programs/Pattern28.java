/*
A
BC
DEF
GHIJ
KLMNO
*/
public class Pattern28 {
    public static void main(String[] args) {
        char k = 'A';
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(k++);
            }
            System.out.println();
        }
    }
}
