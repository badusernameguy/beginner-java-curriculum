public class Problems {
    public static void main(String[] args) {
        // Problem 1
        // Count how many numbers are negative in the array.
        int[] nums = {1,-1,2,3,5,-4,-57,1345};
        int counter = 0;
        for (int i = 0; i < nums.length(); i++) {
            int item = nums[i];
            if (item < 0) {
                counter += 1;
            }
        }
        System.out.println(counter);
        

        // Problem 2
        // Search for "blue" in the array and print if it is found.
        boolean blue = False
        String[] colors = ["red", "orange", "yellow", "green" "purple"];
        for (int i = 0; i < colors.length(); i++) {
            int color = colors[i];
            if (color == "blue") {
                blue = True;
            }
        }
        System.out.println(blue);

        // Problem 3
        // Find the sum of all odd numbers in the array.
        int total = 0;
        for (int i = 0; i < nums.length(); i++) {
            int num = nums[i];
            if (num % 2 != 0) {
                total += 1;
            }
        }
        System.out.println(total);

        // Problem 4
        // Find the biggest number in the array.
        int biggest = 0;
        for (int i = 0; i < nums.length(); i++) {
            int items = nums[1];
            if (items > biggest) {
                biggest = items;
            }
        }
        
        System.out.println(biggest);
        // Problem 5
        // Find the smallest number in the array.
        int smallest = 0;
        for (int i = 0; i < nums.length(); i++) {
            int ite = nums[1];
            if (ite < smallest) {
                smallest = ite;
            }
        }
        
        System.out.println(smallest);

        
    }
}
