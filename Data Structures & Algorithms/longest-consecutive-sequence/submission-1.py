class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        # Edge case: empty array
        if not nums:
            return 0
        
        # Convert to set for O(1) lookups
        num_set = set(nums)
        longest = 0
        
        for num in num_set:
            # Only start counting if num is the start of a sequence
            # (i.e., num-1 doesn't exist in the set)
            if num - 1 not in num_set:
                current_num = num
                current_streak = 1
                
                # Count consecutive numbers
                while current_num + 1 in num_set:
                    current_num += 1
                    current_streak += 1
                
                # Update longest streak
                longest = max(longest, current_streak)
        
        return longest