/* 
* * * * * * * * * *
*                 *
* * * * * * * * * *
*/
public class Pattern31_code2 {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 10; j++) {
                if (i == 0 || i == 2 || j == 0 || j == 9) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
