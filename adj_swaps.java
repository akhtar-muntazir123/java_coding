public class adj_swaps {
    public static void main(String args[]) {
        int nums[] = { 1, 2, 3, 4, 5, 6 };
        int evenMismatched = 0;
        int oddMismatched = 0;
        for (int i = 0; i < nums.length; i += 2) {
            if (nums[i] % 2 == 0) {
                oddMismatched++;
            }
        }

        for (int i = 1; i < nums.length; i += 2) {
            // even index odd number
            if (nums[i] % 2 != 0) {
                evenMismatched++;
            }
        }
        if (evenMismatched == oddMismatched) {
            System.out.println(evenMismatched);
        }

    }
}
