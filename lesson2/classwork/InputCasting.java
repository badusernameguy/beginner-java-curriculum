import java.util.Scanner;

public class InputCasting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Give me your age: ");
        String ageText = scanner.nextLine();
        int age = Integer .parseInt(ageText);
        System.out.println("Next year you will be " + (age+1) + ".");

    }
}