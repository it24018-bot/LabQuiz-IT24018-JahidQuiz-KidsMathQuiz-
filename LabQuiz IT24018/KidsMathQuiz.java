import java.util.Scanner;
public class KidsMathQuiz {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char ans;

        System.out.println("---- Kids Math Quiz ----");

        System.out.println("1) 5 + 3 = ?");
        System.out.println("a) 6   b) 7   c) 8   d) 9");
        System.out.print("Your choice: "); 
        ans = s.next().charAt(0);
        System.out.println(ans=='c' ? "Correct" : "Wrong");

        System.out.println("\n2) 10 - 4 = ?");
        System.out.println("a) 6   b) 5   c) 7   d) 4");
        System.out.print("Your choice: "); 
        ans = s.next().charAt(0);
        System.out.println(ans=='a' ? "Correct" : "Wrong");

        System.out.println("\n3) 4 * 2 = ?");
        System.out.println("a) 6   b) 8   c) 9   d) 7");
        System.out.print("Your choice: "); 
        ans = s.next().charAt(0);
        System.out.println(ans=='b' ? "Correct" : "Wrong");

        System.out.println("\n4) 8 / 2 = ?");
        System.out.println("a) 2   b) 3   c) 4   d) 5");
        System.out.print("Your choice: "); 
        ans = s.next().charAt(0);
        System.out.println(ans=='c' ? "Correct" : "Wrong");

        s.close();
    }
}
