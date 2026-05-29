/*
 10101
 01010
 10101
 01010
 10101
*/
public class Pattern16 {
    public static void main(String[] args) {
        for (int i = 1; i < 6; i++) {
            if (i % 2 == 0) {
                for (int j = 1; j < 6; j++) {
                    if (j % 2 == 0) {
                        System.out.print("1");
                    } else {
                        System.out.print("0");
                    }
                }
            } else {
                for (int j = 1; j < 6; j++) {
                    if (j % 2 != 0) {
                        System.out.print("1");
                    } else {
                        System.out.print("0");
                    }
                }
            }
            System.out.println();
        }
    }
}
