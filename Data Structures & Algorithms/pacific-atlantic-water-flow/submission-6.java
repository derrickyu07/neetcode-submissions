class Solution {


    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int ROWS = heights.length;
        int COLS = heights[0].length;
        boolean[][] pac = new boolean[ROWS][COLS];
        boolean[][] atl = new boolean[ROWS][COLS];

        for (int r = 0; r < ROWS; r++){
            dfs(r,0,pac,heights[r][0],heights);
            dfs(r,COLS-1,atl,heights[r][COLS-1],heights);
        }
        for (int c = 0; c < COLS; c++){
            dfs(0,c,pac,heights[0][c],heights);
            dfs(ROWS-1,c,atl,heights[ROWS-1][c],heights);
        }

        for (int r = 0; r < ROWS; r++){
            for (int c = 0; c < COLS; c++){
                if(pac[r][c] && atl[r][c]){
                    res.add(List.of(r,c));
                }
            }
        }
        return res;
    }

    public void dfs(int r,int c,boolean[][] visited,int prevHeight,int[][] heights){
        int ROWS = heights.length;
        int COLS = heights[0].length;
        if (r < 0 || c < 0 || ROWS <= r || COLS <= c|| visited[r][c] || heights[r][c] < prevHeight){
            return;
        }
        visited[r][c] = true;
        dfs(r+1,c,visited,heights[r][c],heights);
        dfs(r-1,c,visited,heights[r][c],heights);
        dfs(r,c+1,visited,heights[r][c],heights);
        dfs(r,c-1,visited,heights[r][c],heights);
    }
    
}
