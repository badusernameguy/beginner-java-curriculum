public class Casting {
    public static void main(String[] args) {
        double decimalNum = 9.99;
        int truncatedNum = (int) decimalNum;  // Convert double to int by removing the decimal part
        System.out.println(truncatedNum);

        int wholeNum = 7;
        double decimalValue = (double) wholeNum;  // Convert int to double
        System.out.println(decimalValue);

        String numString = "42";
        int numValue = Integer.parseInt(numString);  // Convert String to int
        System.out.println(numValue + 1);

        String decimalString = "3.14";
        double piValue = Double.parseDouble(decimalString);  // Convert String to double
        System.out.println(piValue + 1);

        int num = 100;
        String text = String.valueOf(num);  // Convert number to String
        System.out.println(text);
    }
}