class Solution(object):
    def findWordsContaining(self, words, x):
        """
        :type words: List[str]
        :type x: str
        :rtype: List[int]
        """
        l = []
        for y, i in enumerate(words):
            if x in i:
                l.append(y)
        return l
        
