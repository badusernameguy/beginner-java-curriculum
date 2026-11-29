import java.util.Random;

public class RandomItem {
    public static void main(String[] args) {
        Random random = new Random();
        String[] animals = {"cat", "dog", "rabbit", "hamster", "parrot"};

        int randomIndex = random.nextInt(animals.length);
        String randomAnimal = animals[randomIndex];
        System.out.println("Random animal: " + randomAnimal);
    }
}
