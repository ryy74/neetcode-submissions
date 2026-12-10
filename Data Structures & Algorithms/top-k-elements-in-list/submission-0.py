class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        d = {}

        for n in nums:
            if n in d:
                d[n] += 1
            else:
                d[n] = 1
        
        # d is now number -> frequency

        freq = [[] for _ in range(len(nums) + 1)]

        for val, count in d.items():
            freq[count].append(val)

        res = []

        for count in range(len(freq) - 1, 0, -1):
            for val in freq[count]:
                res.append(val)
                if len(res) == k:
                    return res
        
            
