class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0 ;
        for(int num : apple)
        {
            sum += num;
        }
        Arrays.sort(capacity);
        int right = capacity.length - 1;
        int box = 0;
        while(right >= 0 )
        {
            sum -= capacity[right];
            box++;
            if(sum <= 0 )
            break;
            right--;
        }
        return box;
    }
}
