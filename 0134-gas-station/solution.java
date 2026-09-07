class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sGas = 0 , sCost = 0 ;
        for(int i = 0 ; i < gas.length ; i++)
        {
            sGas += gas[i];
            sCost += cost[i];
        }
        if(sGas < sCost)
            return -1;
        int remGas = 0 , st = 0;
        for(int i = 0 ; i < gas.length ; i++)
        {
            remGas += gas[i] - cost[i];
            if(remGas < 0)
            {
                remGas = 0 ;
                st = i+1;
            }
        }
        return st;
    }
}
