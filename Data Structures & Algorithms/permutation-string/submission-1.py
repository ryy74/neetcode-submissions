class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        if len(s1) > len(s2):
            return False

        matches, need = {}, {}

        left, right = 0, len(s1) - 1

        for i in range(len(s1)):
            if s2[i] in matches:
                matches[s2[i]] += 1
            else:
                matches[s2[i]] = 1
            
            if s1[i] in need:
                need[s1[i]] += 1
            else:
                need[s1[i]] = 1
        
        while right < len(s2) - 1:
            if need == matches:
                return True
            
            matches[s2[left]] -= 1
            if matches[s2[left]] == 0:
                del matches[s2[left]]
            
            left += 1
            right += 1

            if s2[right] in matches:
                matches[s2[right]] += 1
            else:
                matches[s2[right]] = 1
        
        return need == matches