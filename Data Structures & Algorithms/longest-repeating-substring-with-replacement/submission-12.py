class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        maxFreq = 0
        l = 0
        res = 0
        freq = {}

        for i in range(len(s)):
            freq[s[i]] = freq.get(s[i],0)+1
            maxFreq = max(maxFreq, freq[s[i]])

            while i - l +1 -maxFreq > k:
                freq[s[l]] -=1
                l+=1

            res = max(res,i-l+1)
        return res