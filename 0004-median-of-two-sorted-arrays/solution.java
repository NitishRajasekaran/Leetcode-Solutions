import java.util.Arrays;

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] merged = new int[nums1.length + nums2.length];
        int i = 0;
        for (; i < nums1.length; i++) {
            merged[i] = nums1[i];
        }
        for (int j = 0; j < nums2.length; j++, i++) {
            merged[i] = nums2[j];
        }

        Arrays.sort(merged);

        int n = merged.length;
        if (n % 2 == 1) {
            return merged[n / 2];
        } else {
            return (merged[n / 2 - 1] + merged[n / 2]) / 2.0;
        }
    }
}

