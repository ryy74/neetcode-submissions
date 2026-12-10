class Solution:

    def encode(self, strs: List[str]) -> str:
        result = ""

        for string in strs:
            result += str(len(string)).zfill(3) + string
        
        return result

    def decode(self, s: str) -> List[str]:
        result = []
        remaining = s

        while remaining:
            length = int(remaining[0:3])
            word = remaining[3:3 + length]
            result.append(word)
            remaining = remaining[3 + length:]
        
        return result

