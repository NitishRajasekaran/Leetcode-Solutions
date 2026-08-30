class Solution(object):
    def numberOfLines(self, widths, s):
        """
        :type widths: List[int]
        :type s: str
        :rtype: List[int]
        """
        line = 1 
        width =  0
        for i in s :
            w = widths[ord(i)-ord('a')]
            if width + w > 100:
                line += 1
                width = w
            else:
                width += w
        return [line,width]
