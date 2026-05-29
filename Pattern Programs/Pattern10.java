/*
10*01
10*01
10*01
10*01
10*01
*/
public class Pattern10 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (j == 1 || j == 3) {
                    System.out.print("0");
                } else if (j == 2) {
                    System.out.print("*");
                } else {
                    System.out.print("1");
                }
            }
            System.out.println();
        }
    }

}
