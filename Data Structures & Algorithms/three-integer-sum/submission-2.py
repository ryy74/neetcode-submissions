class Solution:
    def threeSum(self, nums: List[int]) -> List[List[int]]:
        nums.sort()

        i = 0

        result = []

        while i < len(nums) - 2:
            # first ensure i is unique, so basically nums[i] != nums[i - 1]
            if i > 0 and nums[i] == nums[i - 1]:
                i += 1
                continue
            
            # solve two sum ii with target ii
            left, right = i + 1, len(nums) - 1

            while left < right:
                total = nums[i] + nums[left] + nums[right]

                # match case
                if total == 0:
                    result.append([nums[i], nums[left], nums[right]])

                    left += 1
                    right -= 1

                    while left < right and nums[left] == nums[left - 1]:
                        left += 1
                    while left < right and nums[right] == nums[right + 1]:
                        right -= 1

                # too low
                elif total < 0:
                    left += 1

                # too high
                else:
                    right -= 1
            
            i += 1
        
        return result