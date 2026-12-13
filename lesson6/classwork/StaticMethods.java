public class StaticMethods {
    static int counter = 0;

    public static void increaseCounter() {
        counter = counter + 1;
        System.out.println("Counter is now " + counter);
    }

    public static int square(int num) {
        return num * num;
    }
}
