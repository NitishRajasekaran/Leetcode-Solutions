class Solution(object):
    def reverseWords(self, s):
        """
        :type s: str
        :rtype: str
        """
        stl = s.split()
        sout = []
        for word in stl:
            sout.append(word[::-1])

        return ' '.join(sout)

        
        
