class Solution(object):
    def lemonadeChange(self, bills):
        """
        :type bills: List[int]
        :rtype: bool
        """
        f , t = 0,0
        for i in bills:
            if i == 5 :
                f += 1
            elif i == 10 :
                if f > 0:
                    f -= 1 
                    t +=1
                else:
                    return False
            else:
                if f > 0 and t > 0:
                    f -= 1
                    t -= 1
                elif f >= 3:
                    f -= 3
                else:
                    return False
        return True
                 
        
