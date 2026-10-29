class Solution {
    public int totalMoney(int n) {
        int week = n/7 ,  day = n%7;
        int total = (week*(week-1)/2)*7;
        total += week*28;
        total += ((day*(day+1))/2)+(week*day);
        return total;

    }
}
