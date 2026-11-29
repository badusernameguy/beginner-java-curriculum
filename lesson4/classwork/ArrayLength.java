public class ArrayLength {
    public static void main(String[] args) {
        String[] fruits = {"apple", "banana", "cherry", "date"};

        int length = fruits.length;
        System.out.println("Number of fruits: " + length);

        String lastFruit = fruits[length - 1];
        System.out.println("Last fruit: " + lastFruit);
    }
}
