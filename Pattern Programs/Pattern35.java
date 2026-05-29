/*
********************
*  **************  *
*  *            *  *
*  *            *  *
*  *            *  *
*  **************  *
********************
*/
public class Pattern35 {
    public static void main(String[] args) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 20; j++) {
                if (i == 0 || i == 1 || i == 5 || i == 6 || j == 0 || j == 3 || j == 16 || j == 19) {
                    if ((j == 1 || j == 2 || j == 17 || j == 18) && (i == 1 || i == 5)) {
                        System.out.print(" ");
                    } else {
                        System.out.print("*");
                    }
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
