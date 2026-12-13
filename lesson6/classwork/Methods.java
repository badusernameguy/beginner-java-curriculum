public class Methods {
    public static int getNumber() {
        return 42;
    }

    public static String makeGreeting() {
        String greeting = "Hello, world!";
        return greeting;
    }

    public static void main(String[] args) {
        int num = getNumber();
        String message = makeGreeting();

        System.out.println(num);
        System.out.println(message);
    }
}
