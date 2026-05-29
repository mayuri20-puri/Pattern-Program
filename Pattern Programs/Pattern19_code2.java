/*
1*0*1
0*1*0
1*0*1
0*1*0
1*0*1
*/
public class Pattern19_code2 {
    public static void main(String[] args) {
        int k = 1;
        for (int i = 0; i < 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (j % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print(k);
                    if (k == 1) {
                        k = 0;
                    } else {
                        k = 1;
                    }
                }
            }
            System.out.println();
        }
    }
}
