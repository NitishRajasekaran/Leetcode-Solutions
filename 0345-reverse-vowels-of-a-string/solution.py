def isv(c):
    low = c.lower()
    if low == 'a' or low == 'e' or low == 'i' or low == 'o' or low == 'u' :
        return True
    else :

        return False

class Solution(object):
    def reverseVowels(self, s):
        """
        :type s: str
        :rtype: str
        """
        s = list(s)
        end = len(s)-1
        start = 0
        while (start < end):
            if isv(s[start]) and isv(s[end]):
                s[start], s[end] = s[end], s[start]
                start += 1
                end -= 1
            elif not isv(s[start]) and isv(s[end]):
                start += 1
            elif  isv(s[start]) and not isv(s[end]):
                end -= 1
            else :
                start += 1
                end -=1
        return ''.join(s)
                


        




        
