class Solution {
    public int subtractProductAndSum(int n) {
        int num;
        int sum = 0 ;
        int mul =1 ;
        while (n!=0)
        {
            num = n%10;
            sum += num;
            mul *= num ;
            n = n / 10 ;
        }
        return mul - sum;
    }
}
