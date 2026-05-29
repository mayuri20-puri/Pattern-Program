/*
12345
54321
12345
54321
12345
*/
public class Pattern12 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            if (i == 1 || i == 3) {
                for (int j = 5; j >= 1; j--) {
                    System.out.print(j);
                }
            } else {
                for (int j = 1; j <= 5; j++) {
                    System.out.print(j);
                }
            }
            System.out.println();
        }
    }
}
