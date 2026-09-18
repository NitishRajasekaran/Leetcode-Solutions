// public class Solution {
//     public String longestPalindrome(String s) {
//         if (s.length() <= 1) {
//             return s;
//         }

//         int maxLen = 1;
//         int start = 0;
//         int end = 0;
//         boolean[][] dp = new boolean[s.length()][s.length()];

//         for (int i = 0; i < s.length(); ++i) {
//             dp[i][i] = true;
//             for (int j = 0; j < i; ++j) {
//                 if (s.charAt(j) == s.charAt(i) && (i - j <= 2 || dp[j + 1][i - 1])) {
//                     dp[j][i] = true;
//                     if (i - j + 1 > maxLen) {
//                         maxLen = i - j + 1;
//                         start = j;
//                         end = i;
//                     }
//                 }
//             }
//         }

//         return s.substring(start, end + 1);
//     }
// }
class Solution {
    public String longestPalindrome(String s) {
        int max = 1 , n = s.length();
        int st = 0 ;
        int end = 0;
        if(n <= 1)
            return s;
        boolean[][] dp = new boolean[n][n];
        for(int i = 0 ; i < n ; ++i)
        {
            dp[i][i] = true;
            for(int j = 0 ; j < i ; ++j)
            {
                if(s.charAt(j) == s.charAt(i) && (i-j <= 2 || dp[j+1][i-1]))
                {
                    dp[j][i] = true;
                    if(i - j + 1 > max)
                    {
                        max  = i - j + 1;
                        st = j ;
                        end = i;
                    }
                }
            }
        }
        return s.substring(st,end+1);
    }

}
