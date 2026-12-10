class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        s = set(nums)
        l = list(s)

        result = 0

        for num in l:
            if num in s:
                count = 1
                original = num

                while num + 1 in s:
                    count += 1
                    s.remove(num + 1)
                    num += 1
                
                num = original

                while num - 1 in s:
                    count += 1
                    s.remove(num - 1)
                    num -= 1
                
                s.remove(original)

                result = max(result, count)
        
        return result