class Solution(object):
    def groupAnagrams(self, strs):
        """
        :type strs: List[str]
        :rtype: List[List[str]]
        """
        d = {}
        for i in strs :
            key = "".join(sorted(i))
            if key not in d :
                d[key] = []
            d[key].append(i)
        return list(d.values())

                    

        
