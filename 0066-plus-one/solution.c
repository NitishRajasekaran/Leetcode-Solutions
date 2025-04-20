/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
 #include <stdlib.h>
int* plusOne(int* digits, int digitsSize, int* returnSize) {
     int carry = 1;  // we want to add one
    int* result = (int*)malloc((digitsSize + 1) * sizeof(int));
    
    for (int i = digitsSize - 1; i >= 0; i--) {
        int sum = digits[i] + carry;
        result[i + 1] = sum % 10;
        carry = sum / 10;
    }
    
    if (carry) {
        result[0] = 1;
        *returnSize = digitsSize + 1;
        return result;
    } else {
        // No carry means we skip the first index
        *returnSize = digitsSize;
        return result + 1;  // Shift pointer to skip leading zero
    }
    
}
