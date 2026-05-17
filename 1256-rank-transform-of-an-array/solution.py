class Solution(object):
    def arrayRankTransform(self, arr):
        srt = sorted(set(arr))
        rank = {}
        for i , num in enumerate (srt):
            rank[num] = i+1
        ans = []
        for num in arr :
            ans.append(rank[num])
        return ans



