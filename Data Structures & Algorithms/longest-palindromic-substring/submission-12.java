class Solution {
    public String longestPalindrome(String s) {
        int l;
        int r;
        int resLen = 0;
        int resIdx = 0;
        for (int i = 0; i < s.length();i++){
            l = i;
            r = i;
            while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)){
                if(resLen < r-l+1){
                    resLen = r-l+1;
                    resIdx = l;
                }
                l--;
                r++;
            }
            l = i;
            r = i+1;
            while (l >=0 && r < s.length() && s.charAt(l) == s.charAt(r)){
                if(resLen < r-l+1){
                    resLen = r-l+1;
                    resIdx = l;
                }
                l--;
                r++;
            }
        }
        return s.substring(resIdx,resIdx+ resLen);
    }
}
