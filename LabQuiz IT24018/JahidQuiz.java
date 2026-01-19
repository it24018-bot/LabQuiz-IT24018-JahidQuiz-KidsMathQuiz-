import java.util.Scanner;

public class JahidQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Which one is a union of Ghatail?\n");

        System.out.println("1. Sandanpur");
        System.out.println("2. Sangrampur");
        System.out.println("3. Deulabari");
        System.out.println("4. Dolapara");
        System.out.println("5. Anahola");

        System.out.print("\nEnter your choice (1-5): ");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("\nCongratulations! Your answer is correct");
        } else {
            System.out.println("\nWrong! Try again");
        }

        input.close();
    }
}
