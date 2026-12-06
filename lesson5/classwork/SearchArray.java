public class SearchArray {
    public static void main(String[] args) {
        String[] fruit = {"banana", "apple"};

        // Find if apple in array and print its index.

        boolean found = false;
        int index = -1;

        for (int i = 0; i < fruit.length; i++) {  // Go through each item in the array
            if (fruit[i].equals("apple")) {  // If the current item is apple
                found = true;  // Mark as found
                index = i;  // Save the index
                break;  // Exit the loop after finding
            }
        }

        if (found == true) {
            System.out.println("Found apple at " + index);
        } else {
            System.out.println("No apples in the array");
        }
    }
}
