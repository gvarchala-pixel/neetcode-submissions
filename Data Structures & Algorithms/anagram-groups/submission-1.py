class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        anagrams_list = []
        chk_list = strs
        while(len(chk_list)):
            non_ana_list = []
            sub_list = [chk_list[0]]
            for j in range(1, len(chk_list)):
                if chk_list[0]==j:
                    sub_list.append(chk_list[j])
                elif sorted(chk_list[0]) == sorted(chk_list[j]):
                    sub_list.append(chk_list[j])
                else:
                    non_ana_list.append(chk_list[j])
            chk_list = non_ana_list
            anagrams_list.append(sub_list)

        return anagrams_list
