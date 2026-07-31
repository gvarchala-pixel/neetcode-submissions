class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        dict_freq = {}
        first = nums[0]
        second = nums[0]
        for i in nums:
            dict_freq[i] = dict_freq.get(i,0) + 1
        sorted_keys = sorted(dict_freq, key=dict_freq.get, reverse=True)
        return sorted_keys[:k]


