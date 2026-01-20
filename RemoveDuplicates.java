class RemoveDuplicates {
    public static void main(String args[]) {
        int nums[] = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        int prev = nums[0];
        int p = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == prev) {
                continue;
            } else {
                nums[p] = nums[i];
                p++;
                prev = nums[i];
            }
        }
        for (int i : nums) {
            System.out.println(i + ",");
        }

    }
}