class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        left, right = 0, 0

        seen = set()

        result = 0

        while right < len(s):
            if s[right] in seen:
                while s[right] in seen:
                    seen.remove(s[left])
                    left += 1
            
            seen.add(s[right])

            result = max(result, right - left + 1)

            right += 1

        return result