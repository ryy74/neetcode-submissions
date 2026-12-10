class Solution:
    def trap(self, height: List[int]) -> int:
        left, right = 1, len(height) - 2
        leftMax, rightMax = height[0], height[-1]

        result = 0

        while left <= right:
            if leftMax <= rightMax:
                fillable = max(0, leftMax - height[left])
                leftMax = max(leftMax, height[left])
                result += fillable
                left += 1
            else:
                fillable = max(0, rightMax - height[right])
                rightMax = max(rightMax, height[right])
                result += fillable
                right -= 1
        
        return result