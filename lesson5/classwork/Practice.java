public class Practice {
    public static void main(String[] args) {
        // Problem 1
        // Count how many times "Alex" appears in the array.
        String[] arr = {"Alex", "Alex", "elephant", "Alex", "elephant"};
        int Counter == 0;
        
        for (int i = 0; i < arr.length; i++) {
            String item = arr[i];
            if (item == "Alex") {
                Counter += 1;
            }
            
        }
        System.out.println(Counter);

        // Problem 2
        // Search for "elephant" in the array and print if it's found.
        Boolean elephant = False;
        for (int i = 0; i < arr.length; i++) {
            String item = arr[i];
            if (item == "elephant") {
                elephant = True;
            }
            
        }
        System.out.println(elephant);

        // Problem 3
        // Find and print the sum of all the numbers greater than 25 in the array.
        int[] numbers = [1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40];
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            int items = numbers[i];
            if (items > 25) {
                sum += items
            }
            
        }
        System.out.println(sum);
        // Problem 4
        // Find and print the biggest number in the array.
        int biggest = 0
        for (int i = 0; i < numbers.length; i++) {
            int item = numbers[i];
            if (item > biggest) {
                biggest = item;
            }
            
        }
        System.out.println(biggest);
        
        // Problem 5
        // Count how many even numbers are in the array.
        int evens = 0
        for (int i = 0; i < numbers.length; i++) {
            int ite = numbers[i];
            if (ite % 2 != 1) {
                evens += 1;
            }
            
        }
        System.out.prinln(evens);
    }
}
