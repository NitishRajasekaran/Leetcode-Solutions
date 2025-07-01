class Solution {
    public boolean canAliceWin(int[] nums) {
        int one = 0;
        int two = 0;

        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            int digits = 0;
            int original = n;  // preserve original number

            while (n != 0) {
                n = n / 10;
                digits++;
            }

            if (digits == 1) {
                one += original;
            } else if (digits == 2) {
                two += original;
            }
        }

        return one != two; 

    }
}
