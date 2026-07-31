class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        anagrams_list = []
        ana_dict = {}
        chk_list = strs
        for i in strs:
            srt_wd = "".join(sorted(i))
            ana_dict.setdefault(srt_wd, []).append(i)
        anagrams_list = list(ana_dict.values())
        return anagrams_list
