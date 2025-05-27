void merge(int* nums1, int nums1Size, int m, int* nums2, int nums2Size, int n) {
    int x = m+n;
int i;int temp,j;
for(i=0;i<n;i++)
{
    nums1[i+m]=nums2[i];

}
for(i=0;i<x-1;i++)
{
    for(j=0;j<x-1-i;j++)
    {
        if(nums1[j]>nums1[j+1])
        {
            temp = nums1[j];
            nums1[j]=nums1[j+1];
            nums1[j+1]=temp;
        }
       
        
    }
    
}

}
