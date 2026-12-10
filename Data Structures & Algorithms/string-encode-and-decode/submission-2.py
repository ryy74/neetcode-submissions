class Solution:

    def encode(self, strs: List[str]) -> str:
        result = ""

        for string in strs:
            result += str(len(string)).zfill(3) + string
        
        return result
        
    def decode(self, s: str) -> List[str]:
        result = []

        i = 0

        while i < len(s):
            length = int(s[i : i + 3])
            string = s[i + 3 : i + 3 + length]
            result.append(string)
            i += 3 + length

        return result
