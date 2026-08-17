class Solution {
    public int[] separateDigits(int[] nums) {
        String s = "";
        for(int num : nums)
            s += num;
        int[] res = new int[s.length()];
        int i = 0;
        for(char ch : s.toCharArray())
            res[i++] = Character.getNumericValue(ch);
        return res;
    }
}
