class Solution:
    def minimumDifference(self, nums: List[int], k: int) -> int:
        nums.sort()

        left, right = 0, k - 1

        minimum = float("inf")

        while right < len(nums):
            minimum = min(minimum, nums[right] - nums[left])
            right += 1
            left += 1
        
        return minimum