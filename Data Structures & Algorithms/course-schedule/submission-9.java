class Solution {
    Set<Integer> visited = new HashSet<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> crseMap = new HashMap<>();
        for (int[] prereq: prerequisites){
            crseMap.computeIfAbsent(prereq[0],k -> new ArrayList<>()).add(prereq[1]);
        }
        for (int i = 0; i < numCourses;i++){
            if (!dfs(i,crseMap)){
                return false;
            }
        }
        return true;
    }

    public boolean dfs(int course,Map<Integer,List<Integer>> crseMap){
        if (visited.contains(course)){
            return false;
        }
        if (!crseMap.containsKey(course) || crseMap.get(course).isEmpty()){
            return true;
        }
        visited.add(course);

        for (int pre: crseMap.get(course)){
            if (!dfs(pre, crseMap)){
                return false;
            }
        }
        visited.remove(course);
        crseMap.put(course, List.of());
        return true;
    }
}
