class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)

        pref, suf = [1] * n, [1] * n

        for i in range(1, n):
            pref[i] = pref[i - 1] * nums[i - 1]
        
        for i in range(n - 2, -1, -1):
            suf[i] = suf[i + 1] * nums[i + 1]
        
        result = [0] * n

        for i in range(0, n):
            result[i] = pref[i] * suf[i]
        
        return result