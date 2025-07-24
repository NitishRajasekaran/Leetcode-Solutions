class Solution {
    public boolean isHappy(int n) {
        int num = n ;int d;
        while(num>0)
	{
		int sum = 0;

	while((num > 0))
	{
		d = num % 10;
		sum += (d*d);
		num /= 10;
		
	}
	num = sum;
	if(sum<10 && sum!=7)
	{
		break;
	}
	}
        return num == 1;
    }
}
