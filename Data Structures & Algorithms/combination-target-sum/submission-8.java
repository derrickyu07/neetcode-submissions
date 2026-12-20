class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        dfs(0,new ArrayList<>(),0,nums,target);
        return res;
    }

    public void dfs(int i,List<Integer> cur,int total,int[] nums, int target){
        if (total == target){
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int j = i;j < nums.length;j++){
            if (total + nums[j] <= target){
                cur.add(nums[j]);
                dfs(j,cur,total+nums[j],nums,target);
                cur.remove(cur.size()-1);
            }
        }
    }
}
