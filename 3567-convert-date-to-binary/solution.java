class Solution {
    public String convertDateToBinary(String date) {
        String[] arr = date.split("-");
        String k = "";
        for(int i = 0; i < 2 ; i++)
        {
            int n = Integer.parseInt(arr[i]);
            k += Integer.toBinaryString(n);
            k += "-";
        }
        k += Integer.toBinaryString(Integer.parseInt(arr[2]));
        return k;
    }
}
