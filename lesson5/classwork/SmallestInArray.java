public class SmallestInArray {
    public static void main(String[] args) {
        int[] nums = {12, 7, 33, 5, 18};

        int smallest = nums[0];  // Start by assuming the first item is the smallest
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < smallest) {
                smallest = nums[i];
            }
        }

        System.out.println("The smallest item: " + smallest);
    }
}
