int numberOfSteps(int nums) {
    int i = 0;
    while(nums>0)
    {
        if(nums%2==0)
        {
            nums = nums/2;
            i++;
        }
        else
        {
            nums = nums-1;
            i++;
        }
        
    }
    return i;
}
