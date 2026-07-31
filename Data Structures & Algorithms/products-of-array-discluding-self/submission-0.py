class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        n = len(nums)
        answer = [1] * n
        left_product = 1
        for i in range(n):
            answer[i] = left_product
            left_product *= nums[i]
        right_prod = 1
        for i in range(n-1, -1, -1):
            answer[i] *= right_prod
            right_prod *= nums[i]
        return answer