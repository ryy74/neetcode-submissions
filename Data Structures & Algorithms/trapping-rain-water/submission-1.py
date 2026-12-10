class Solution:
    def trap(self, height: List[int]) -> int:
        # at position i, leftMax is the maximum of all bars from 0 to i - 1, rightMax is the maximum of all bars from i + 1 to len(height) - 1
        # therefore we have two pointers, left/right, and at each one, we find the min leftMax and rightMax
        # if its leftMax, we know at pointer left, we can put a max of leftMax water - height[left], then move leftMax in (its possible height[left] > leftMax, so we could end up only being able to put 0 water)
        # same for right
        # and we just keep a running total of water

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