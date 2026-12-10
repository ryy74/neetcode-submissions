class Solution:
    def insert(self, intervals: List[List[int]], newInterval: List[int]) -> List[List[int]]:
        if len(intervals) == 0:
            return [newInterval]

        result = []
        i = 0
        used = False

        big = [-1, -1]

        while i < len(intervals):
            interval = intervals[i]

            if not used and newInterval[0] <= interval[1]:
                if newInterval[1] >= interval[0]:
                    big[0] = min(interval[0], newInterval[0])

                    while i < len(intervals) and newInterval[1] >= intervals[i][0]:
                        big[1] = max(newInterval[1], intervals[i][1])
                        i += 1
                    
                    result.append(big)
                    used = True
                else:
                    result.append(newInterval)
                    result.append(interval)
                    used = True
                    i += 1
            else:
                result.append(interval)
                i += 1
            
        if not used:
            result.append(newInterval)
            
        return result
                