class Solution:
    def findMaximizedCapital(self, k: int, w: int, profits: List[int], capital: List[int]) -> int:
        profit_and_cost = []
        for i in range(0, len(profits)):
            profit_and_cost.append([profits[i], capital[i]])
        
        profit_and_cost.sort()
        profit_and_cost.reverse()

        for i in range(k):
            found = False

            for j in range(len(profit_and_cost)):
                if profit_and_cost[j][1] <= w:
                    w += profit_and_cost[j][0]
                    profit_and_cost.pop(j)
                    found = True
                    break

        return w