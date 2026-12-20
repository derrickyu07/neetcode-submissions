class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> sSet = new HashSet<>();
        int l =0;
        int res = 0;
        for (Character c:s.toCharArray()){
            while(sSet.contains(c)){
                sSet.remove(s.charAt(l));
                l++;
            }
            sSet.add(c);
            res = Math.max(res,sSet.size());
        }
        return res;
    }
}
