/*
 1*2*3
 1*2*3
 1*2*3
 1*2*3
 1*2*3
*/
public class Pattern17 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            int k = 1;
            for (int j = 0; j < 5; j++) {
                if (j == 1 || j == 3) {
                    System.out.print("*");
                } else {
                    System.out.print(k++);
                }
            }
            System.out.println();
        }
    }
}
