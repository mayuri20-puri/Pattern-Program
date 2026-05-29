/*
1*0*1
0*1*0
1*0*1
0*1*0
1*0*1
*/
public class Pattern19 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 1 || i == 3) {
                    if (j == 1 || j == 3) {
                        System.out.print("*");
                    } else if (j == 2) {
                        System.out.print("1");
                    } else {
                        System.out.print("0");
                    }
                } else {
                    if (j == 1 || j == 3) {
                        System.out.print("*");
                    } else if (j == 2) {
                        System.out.print("0");
                    } else {
                        System.out.print("1");
                    }
                }
            }
            System.out.println();
        }
    }
}
