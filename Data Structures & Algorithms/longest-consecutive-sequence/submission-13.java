class Solution {
    public int longestConsecutive(int[] nums) {
        int res = 0;
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }

        for (int i = 0; i < nums.length;i++){
            if (!numSet.contains(nums[i]-1)){
                int length = 1;
                while(numSet.contains(length + nums[i])){
                    length+=1;
                }
                res = Math.max(res,length);
            }
        }
        return res;
    }
}
