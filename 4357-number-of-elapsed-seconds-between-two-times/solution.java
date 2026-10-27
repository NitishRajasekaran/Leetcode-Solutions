class Solution {
    public int secondsBetweenTimes(String s, String e) {
        String[] sTime = s.split(":");
        String[] eTime = e.split(":");
        int[] num1 = new int[3];
        int[] num2 = new int[3];
        for(int i = 0 ; i < 3 ; i++)
        {
            num1[i] = Integer.parseInt(sTime[i]);
            num2[i] = Integer.parseInt(eTime[i]);
        }
        int sum = 0 ;
        sum += (num2[0]-num1[0])*3600;
        sum += (-num1[1]+num2[1])*60;
        sum += (-num1[2] +num2[2]);
        return sum;
    }
}
