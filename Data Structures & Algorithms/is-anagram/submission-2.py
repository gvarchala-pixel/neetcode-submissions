class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        isanagram = True
        if len(s) == len(t):
            isanagram = True
        else:
            return False

        s = list(s)
        t = list(t)
        for i in range(len(s)):
            if t[i] in s:
                s.remove(t[i])
            else:
                return False
        return isanagram

        