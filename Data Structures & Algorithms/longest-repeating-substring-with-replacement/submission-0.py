class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        table = {}

        result, left, right = 0, 0, 0

        while right < len(s):
            if s[right] in table:
                table[s[right]] += 1
            else:
                table[s[right]] = 1

            while right - left + 1 - max(table.values()) > k:
                table[s[left]] -= 1
                left += 1

            result = max(result, right - left + 1)
            
            right += 1
        
        return result