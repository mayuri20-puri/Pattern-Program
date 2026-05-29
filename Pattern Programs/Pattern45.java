/*
* * * * *
* * * *
* * *
* *
*
* *
* * *
* * * *
* * * * *
*/
public class Pattern45 {
    public static void main(String[] args) {
        int k = 5;
        for (int i = 0; i < 9; i++) {
            for (int j = k; j > 0; j--) {
                System.out.print("* ");
            }
            if (i >= 4) {
                k++;
            } else {
                k--;
            }
            System.out.println();
        }
    }
}
