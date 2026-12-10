class Solution:
    def isValid(self, s: str) -> bool:
        stack = []

        table = {
            "}": "{",
            ")": "(",
            "]": "[",
        }

        for char in s:
            if char in table.values():
                stack.append(char)
            elif stack:
                if stack[-1] != table[char]:
                    return False
                stack.pop()
            else:
                return False
        
        return len(stack) == 0