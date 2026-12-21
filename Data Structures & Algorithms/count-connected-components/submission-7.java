class Solution {
    Map<Integer,List<Integer>> eMap;
    boolean[] visited;
    public int countComponents(int n, int[][] edges) {

        eMap = new HashMap<>();
        visited = new boolean[n];
        for (int[] edge: edges){
            eMap.computeIfAbsent(edge[0],k->new ArrayList<>()).add(edge[1]);
            eMap.computeIfAbsent(edge[1],k->new ArrayList<>()).add(edge[0]);
        }
        int res =0;
        for (int i = 0; i < n;i++){
            if(!visited[i]){
                visited[i] = true;
                dfs(i);
                res++;
            }
        }
    return res;
    }

    public void dfs(int i){
        for(int nei:eMap.getOrDefault(i,List.of())){
            if(!visited[nei]){
                visited[nei] = true;
                dfs(nei);
            }
        }
        return;
    }
}
