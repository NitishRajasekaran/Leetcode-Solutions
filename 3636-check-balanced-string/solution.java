class Solution {
    public boolean isBalanced(String num) {
 char[] nums = num.toCharArray();
	int eve = 0 , odd = 0 ;
	
	for(int i = 0 ; i < nums.length; i++)
	{
		char c = nums[i];
		if(i %2 == 0)
		{
			eve = eve + Integer.parseInt(String.valueOf(c));
		}
		else
		{

			odd = odd+ Integer.parseInt(String.valueOf(c));
		}
	}
    return odd ==  eve;
    }
}
