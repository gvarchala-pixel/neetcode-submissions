class Solution:

    def encode(self, strs: List[str]) -> str:
        encoded = "".join(f"{len(s)}#{s}" for s in strs)
        return encoded


    def decode(self, s: str) -> List[str]:
        final_list = []
        i = 0
        if str == "":
            return ""
        while i < len(s):
            j=i
            while j < len(s) and s[j].isdigit():
                j+=1
            str_len = int(s[i:j])
            final_list.append(s[j+1:j+1+str_len])
            i = j+1+str_len

        return final_list
