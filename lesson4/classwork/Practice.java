import java.util.Random;

public class Practice {
    public static void main(String[] args) {
        // Problem 1
        // Create an array of 4 cars.
        // Print the first car and the last car.
        String[] cars = {"car1". "car2", "car3", "car4"};
        System.out.println(cars[0]);
        System.out.println(cars[3]);
            
        // Problem 2
        // Create an array of 5 numbers.
        // Print the number at index 2.
        int[] nums = {1,2,3,4};
        print(nums[2]);
        

        // Problem 3
        // Create an array of 3 cities.
        // Print the length of the array.
        String[] cities = {"1",'2','3'};
        int len = cities.length;
        print(len);

        // Problem 4
        // Create an array of 6 file extensions.
        // Print a random one.
        String[] extensions = {"1","2","3","4","5","6",}
        int index = random.nextInt(extensions.length);
        System.out.println(extensions[index]);
    
        // Problem 5
        // Create an array of 5 animals.
        // Use a for loop to print each animal.
        String[] animals = ["dog", "cat", "mouse", "lion", "deer"];
        for (int i = 0; i<animals.length; i++){
            System.out.println(animals[i]);
        }
            
    }
}
