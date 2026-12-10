class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals.sort()

        result, curr = [], [intervals[0][0], intervals[0][1]]

        i = 1

        while i < len(intervals):
            if intervals[i][0] <= curr[1]:
                curr[1] = max(curr[1], intervals[i][1])
            else:
                result.append(curr)
                curr = [intervals[i][0], intervals[i][1]]
            
            i += 1
        
        result.append(curr)
        
        return result