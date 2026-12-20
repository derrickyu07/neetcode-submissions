class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> numMap = new HashMap<>();
        List<Integer>[] freq = new List[nums.length+1];
        for (int i = 0;i<freq.length;i++){
            freq[i] = new ArrayList<>();

        }
        for (int i = 0;i< nums.length;i++){
            numMap.merge(nums[i],1,Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry:numMap.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }
        int index = 0;
        int[] res = new int[k];
        for(int i = freq.length - 1;i > 0 && index < k;i--){
            for(int j: freq[i]){
                res[index++]=j;
                if(index==k){
                    return res;
                }
            }
        }
        return res;
    }
}
