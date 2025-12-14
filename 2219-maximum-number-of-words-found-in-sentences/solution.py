class Solution(object):
    def mostWordsFound(self, sentences):
        """
        :type sentences: List[str]
        :rtype: int
        """
        count = 0
        for i in range(len(sentences)):
            s = sentences[i].split(" ")
            for j in s:
                count += 1
            if i == 0:
                prev = count
            else:
                if prev < count :
                    prev = count
            count = 0
        return prev

        
