class Solution(object):
    def myAtoi(self, s):
        si =1
        num = 0
        s = s.lstrip()
        for i in range(len(s)):
            if s[i] == "-" and i==0:
                si = -1
            elif s[i] == "+" and i == 0:
                si = 1
            elif not s[i].isdigit():
                break
            else:
                num = (num*10)+int(s[i])
        
        if num*si > 2**(31)-1:
            return 2**(31)-1
        elif num*si < (-1)*(2**(31)):
            return (-1)*(2**(31))
        return num*si
                
        

         
        
