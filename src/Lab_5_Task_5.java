import java.util.Scanner;

public class Lab_5_Task_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = input.nextLine().toLowerCase();
        String reversed = new StringBuilder(word).reverse().toString();

        if (word.equals(reversed))
            System.out.println("The entered word is a palindrome.");
        else
            System.out.println("Your word is not a palindrome.");
    }
}