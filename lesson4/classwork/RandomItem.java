import java.util.Random;

public class RandomNumber {
    public static void main(String[] args) {
        Random random = new Random();

        for (int i = 0; i < 10; i++) {
            int num = random.nextInt(10) + 1;  // Picks a random integer between 1 and 10 (inclusive)
            System.out.println(num);
        }
    }
}
