public class WhileLoop {
    public static void main(String[] args) {
        int i = 1;  // Start with i equal to 1
        while (i < 5) {  // Repeat the loop while i is less than 5
            System.out.println("Hello!");  // Print "Hello!" each time the loop runs
            i = i + 1;  // Increase i by 1 each time the loop runs so the loop eventually stops
        }

        // Error: infinite loop
        // int x = 1;
        // while (x < 5) {
        //     System.out.println("Beep!");
        // }

        int j = 1;
        while (j < 5) {
            System.out.println(j);
            j = j + 1;
        }
    }
}
