class Solution {
    public String[] sortPeople(String[] names, int[] h) {
        HashMap<Integer , String> hm = new HashMap<>();
        String[] res = new String[h.length];
        for(int i = 0 ; i < names.length ; i++)
        {
            hm.put(h[i] , names[i]);
        }
        Arrays.sort(h);
        for(int i = 0 ; i < h.length ; i++)
        {
            res[i] = hm.get(h[h.length-i-1]);
        }
        return res;
    }
}
