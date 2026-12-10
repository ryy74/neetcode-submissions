class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        table = {}

        for num in nums:
            if num in table:
                table[num] += 1
            else:
                table[num] = 1
        
        freq = [[] for _ in range(len(nums) + 1)]

        for num in table:
            freq[table[num]].append(num)
        
        result = []

        for i in range(len(freq) - 1, -1, -1):
            result.extend(freq[i])
            if len(result) == k:
                return result