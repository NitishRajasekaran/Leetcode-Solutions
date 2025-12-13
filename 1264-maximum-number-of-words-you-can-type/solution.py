class Solution(object):
    def canBeTypedWords(self, text, brokenLetters):
        """
        :type text: str
        :type brokenLetters: str
        :rtype: int
        """
        count = 0
        arr = text.split(" ")
        
        for i in arr:
            for j in brokenLetters:
                if j in i :
                    break
            else:
                count += 1     
        return count
        
