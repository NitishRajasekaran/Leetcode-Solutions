class Solution:
    def isPalindrome(self, x: int) -> bool:
        if x<0:
            return False
        pal = 0
        temp = x
        while temp!=0:
            n=temp%10
            pal = pal*10+n
            temp//=10
        return pal==x
        
