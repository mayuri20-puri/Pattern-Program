/*
abcde
fghi
jkl
mn
o
*/
public class Pattern29 {
    public static void main(String[] args) {
        char k = 'a';
        for (int i = 0; i < 5; i++) {
            for (int j = 5; j > i; j--) {
                System.out.print(k++);
            }
            System.out.println();
        }
    }
}
