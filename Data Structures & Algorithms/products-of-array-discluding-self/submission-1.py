class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        prefix, suffix = [1] * len(nums), [1] * len(nums)

        for i in range(1, len(prefix)):
            prefix[i] = prefix[i - 1] * nums[i - 1]
        
        for i in range(len(suffix) - 2, -1, -1):
            suffix[i] = suffix[i + 1] * nums[i + 1]
        
        result = [0] * len(nums)

        for i in range(0, len(result)):
            result[i] = prefix[i] * suffix[i]
        
        return result