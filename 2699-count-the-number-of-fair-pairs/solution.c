 #include <stdlib.h>  // for qsort

// Comparison function for qsort
int cmp(const void* a, const void* b) {
    return (*(int*)a - *(int*)b);  // ascending order
}
long long countFairPairs(int* nums, int numsSize, int lower, int upper) {
  long long count = 0;

    // Step 1: Sort the array
    qsort(nums, numsSize, sizeof(int), cmp);

    // Step 2: Loop through each i and use binary search to find valid j's
    for (int i = 0; i < numsSize; i++) {
        int l = numsSize, r = i;

        // Binary search for left bound (nums[i] + nums[j] >= lower)
        int left = i + 1, right = numsSize - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[i] + nums[mid] >= lower) {
                l = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        // Binary search for right bound (nums[i] + nums[j] <= upper)
        left = i + 1, right = numsSize - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[i] + nums[mid] <= upper) {
                r = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (l <= r) {
            count += (r - l + 1);
        }
    }

    return count;
 }
  
