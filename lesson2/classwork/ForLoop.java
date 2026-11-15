public class ForLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 4; i++) {  // loop runs 4 times
            System.out.println("Hello world!");
        }

        for (int i = 0; i < 1 + 2; i++) {  // loop runs 3 times
            System.out.println("Moo!");
        }

        int num = 6;
        for (int i = 0; i < num; i++) {  // loop runs 6 times
            System.out.println("Bark!");
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(i);  // i goes from 0-4
        }

        // You can also use i to print different sequences of numbers:
        for (int i = 0; i < 5; i++) {
            System.out.println(i * 2);  // prints 0, 2, 4, 6, 8 (each i multiplied by 2)
        }
    }
}