class Solution {
    public int characterReplacement(String s, int k) {
        int maxFreq = 0;
        int l = 0;
        int res = 0;
        Map<Character,Integer> sMap = new HashMap<>();
        for (int i = 0;i < s.length();i++){
            sMap.merge(s.charAt(i),1,Integer::sum);
            maxFreq = Math.max(maxFreq,sMap.get(s.charAt(i)));
            while(i - l -maxFreq+1 > k){
                sMap.put(s.charAt(l),sMap.get(s.charAt(l))-1);
                l++;
            }
            res = Math.max(res,i-l+1);
        }
        return res;
    }
}
