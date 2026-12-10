class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        table = {} # char -> occurence count

        left, right = 0, 0

        result = 0

        while right < len(s):
            if s[right] in table:
                table[s[right]] += 1
            else:
                table[s[right]] = 1

            while table and right - left + 1 - max(table.values()) > k:
                table[s[left]] -= 1
                if table[s[left]] == 0:
                    del table[s[left]]
                left += 1
            
            result = max(result, right - left + 1)
            right += 1

        return result
                