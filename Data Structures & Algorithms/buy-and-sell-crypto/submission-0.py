class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        current = 0

        left, right = 0, 0

        while right < len(prices):
            diff = prices[right] - prices[left]
            current = max(current, diff)
            if prices[right] < prices[left]:
                left = right
            
            right += 1
        
        return current