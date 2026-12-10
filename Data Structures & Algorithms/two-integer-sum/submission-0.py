class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        table = {}

        for i, x in enumerate(nums):
            if x in table:
                return [table[x], i]
            else:
                table[target - x] = i