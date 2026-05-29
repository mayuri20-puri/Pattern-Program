/*
ABCDE
EDCBA
ABCDE
EDCBA
ABCDE
*/
public class Pattern24 {
    public static void main(String[] args) {
        for (int i = 1; i < 6; i++) {
            if (i % 2 == 0) {
                for (char j = 'E'; j >= 'A'; j--) {
                    System.out.print(j);
                }
            } else {
                for (char j = 'A'; j <= 'E'; j++) {
                    System.out.print(j);
                }
            }
            System.out.println();
        }
    }
}
