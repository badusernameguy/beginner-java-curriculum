import java.util.Scanner ;

public class Practice {
    public static void main(String[] args) {
        // Problem 1
        // Create a variable for your age.
        // Calculate and print how many decades old you are, rounded down.
        int age = 13;
        int decades = age / 10;
        System.out.println("I am " + decades + " decades old!");

        // Problem 2
        // Create a variable for a number.
        // Print the result of multiplying that number by 5.
        int num = 10;
        System.out.println(num*5);

        // Problem 3
        // Use a for loop to print "I will learn Java!" 3 times.
        for (int i = 0; i<3; i++ ) {
            System.out.println("I will learn Java!");

        }


        // Problem 4
        // Ask the user for their name.
        // Print a greeting using their name.
        Scanner scanner = new Scanner(System.in);
        System.out.println("Whats your name? ");
        String name = scanner.nextLine();
        System.out.println("Hello "+ name);


        // Problem 5
        // Ask the user for a number.
        // Convert it to an int and print the number plus 10.
        System.out.println("Give me a number: ");
        String number = scanner.nextLine();
        int number1 = Integer.parseInt(number);

        System.out.println(number1+10);
    }
}
