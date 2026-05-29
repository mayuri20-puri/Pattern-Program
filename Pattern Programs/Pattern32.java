/*
**********************
* Puri Mayuri Govind *
**********************
*/
public class Pattern32 {
    public static void main(String[] args) {
        String s = "Puri Mayuri Govind";
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < s.length() + 4; j++) {
                if (i == 0 || i == 2 || j == 0 || j == (s.length() + 3)) {
                    System.out.print("*");
                } else {
                    if (j == 1 || j == (s.length() + 2)) {
                        System.out.print(" ");
                    } else {
                        System.out.print(s.charAt(j - 2));
                    }
                }
            }
            System.out.println();
        }
    }
}