/*
A
AB
ABC
ABCD
ABCDE 
*/
public class Pattern26 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            char k = 'A';
            for (int j = 0; j <= i; j++) {
                System.out.print(k++);
            }
            System.out.println();
        }
    }
}