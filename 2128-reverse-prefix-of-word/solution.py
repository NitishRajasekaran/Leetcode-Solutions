class Solution(object):
    def reversePrefix(self, word, ch):
        """
        :type word: str
        :type ch: str
        :rtype: str
        """
        s = list(word)
        rev = ""
        ind = 0
        if ch not in s :
            return word
        for i in range(len(s)):
            rev += s[i]
            if s[i] == ch :
                ind = i
                break
        rev = rev[::-1]+word[ind+1:]
        return rev

        
