class Solution:
    def isPalindrome(self, s: str) -> bool:
        s = s.replace(" ","")
        s = s.lower()
        s = re.sub(r'[^a-z0-9]', '', s)
        ln = len(s)
        if s[0:ln] == s[::-1]:
            return True
        else:
            return False
        