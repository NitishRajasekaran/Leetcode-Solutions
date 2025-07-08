class Solution(object):
    def heightChecker(self, heights):
        """
        :type heights: List[int]
        :rtype: int
        """
        expected = sorted(heights)
        c = 0
        for i in range(len(heights)):
            if(heights[i] != expected[i]):
                c +=1
        return c
        
