class Solution {
    Map<Integer, List<Integer>> eMap;
    Set<Integer> visited;
    public boolean validTree(int n, int[][] edges) {
        if (edges.length < n - 1){
            return false;
        }
        eMap = new HashMap<>();
        visited = new HashSet<>();
        for (int[] edge: edges){
            eMap.computeIfAbsent(edge[0],k->new ArrayList<>()).add(edge[1]);
            eMap.computeIfAbsent(edge[1],k->new ArrayList<>()).add(edge[0]);
        }
        return dfs(0,-1) && visited.size() == n;

    }
    public boolean dfs(int node, int par){
        if(visited.contains(node)){
            return false;
        }
        visited.add(node);
        if (eMap.get(node) == null){
            return true;
        }
        for(int nei:eMap.get(node)){
            if (nei == par){
                continue;
            }
            if(!dfs(nei,node)){
                return false;
            }
        }
        return true;
    }
}
