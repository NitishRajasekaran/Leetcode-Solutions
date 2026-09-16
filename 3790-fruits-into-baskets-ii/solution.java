class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int rem = 0 ;int n = fruits.length;
        boolean[] used = new boolean[n];
        for(int i = 0 ; i < fruits.length ; i++)
        {
                boolean placed = false;
            for(int j = 0 ; j < n ; j++)
            {
                if(!used[j] && baskets[j] >= fruits[i])
                {
                    placed = true;
                    used[j] = true;
                    break;
                }
            }
            if(!placed)
                rem++;
        }
        return rem;
    }
}
