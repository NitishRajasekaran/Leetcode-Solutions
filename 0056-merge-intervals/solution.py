class Solution(object):
    def merge(self, intervals):
        """
        :type intervals: List[List[int]]
        :rtype: List[List[int]]
        """
        l = []
        intervals.sort()
        prev = intervals[0]
        for i in range(1,len(intervals)):
            if intervals[i][0] <= prev[1]:
                prev[1] = max(prev[1] , intervals[i][1])
            else:
                l.append(prev)
                prev  = intervals[i]
        l.append(prev)
        return l        
