class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer> hm = new HashMap<>();
        for(char x = 'a' ; x <= 'z' ; x++)
        {
            hm.put(x,0);
        }
        for(char s : text.toCharArray())
        {
            hm.put(s,hm.getOrDefault(s,0)+1);
        }
        int arr[] = {hm.get('b'),hm.get('a'),hm.get('n'),(int)hm.get('l')/2,(int)hm.get('o')/2};
        int min =Integer.MAX_VALUE;
        for(int i = 0 ; i < arr.length ; i++)
            min = Math.min(min,arr[i]);
        return min;
    }
}
