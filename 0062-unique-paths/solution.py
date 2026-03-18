class Solution(object):
    def __init__(self):
        self.table = []
    def uniquePaths(self, m, n):
        self.table = [-1]* (m+1)
        for i in  range(len(self.table)) :
            self.table[i] = [-1]*(n+1)
        self.rec(m,n)
        return self.table[m][n]

    def rec(self,m,n):
        if m == 1 or n ==1 :
            self.table[m][n] = 1
            return 1
        if self.table[m][n] == -1:
            x = self.rec(m-1,n) + self.rec(m,n-1)
            self.table[m][n] = x
            return x
        else:
            return self.table[m][n]
       
 

        
