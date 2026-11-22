class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        withoutduplicates = set(nums)
        return len(withoutduplicates) != len(nums)
        
        