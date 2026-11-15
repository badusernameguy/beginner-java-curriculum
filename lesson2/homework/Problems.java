import java.util.Scanner;

public class Problems {
    public static void main(String[] args) {
        // Problem 1
        // Create two integer variables and print their sum.
        int num1 = 1;
        int num2 = 1;
        System.out.println(num1 + num2);
        

        // Problem 2
        // Create a decimal number.
        // Cast it to an int and print the result.
        double decimal = 1.1;
        int decimal2 = (int) decimal;
        System.out.println(decimal2);

        // Problem 3
        // Use a for loop to print the numbers 1 through 5.
        for (int i =1; i<6; i++  ) {
            System.out.println(i);

        }

        // Problem 4
        // Ask the user for their favorite food and print it in a sentence.
        Scanner scanner = new Scanner(System.in);

        System.out.println("Whats your favorite food? ");

        String food = scanner.nextLine();

        System.out.println("My favorite food is also " + food);

        // Problem 5
        // Ask the user for their age.
        // Convert it to an int and print their age in 5 years.
        System.out.println("How old are you? ");
        String age = scanner.nextLine();

        int age2 = Integer.parseInt(age);

        System.out.println("In 5 years you are going to be " + (age2 + 5));

    }   
}
