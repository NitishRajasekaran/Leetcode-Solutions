/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* runningSum(int* nums, int numsSize, int* returnSize) {
    int sum=0 ; int *arr;int i;
    arr = (int*)malloc(numsSize*sizeof(int));
    for(i=0;i<numsSize;i++)
    {
        sum+=nums[i];
        arr[i]=sum;

    }
        *returnSize = numsSize;
        return arr; 

    
}
