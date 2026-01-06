class Solution(object):
    def sortSentence(self, s):
        """
        :type s: str
        :rtype: str
        """
        s = s[::-1].split()
        s.sort()
        res = [] 
        for i in s :
            res.append(i[1::][::-1])
        return " ".join(res)
