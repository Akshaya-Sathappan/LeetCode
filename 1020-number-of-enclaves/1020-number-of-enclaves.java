class Solution {
    public int numEnclaves(int[][] grid) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int noOfLandCells = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[i].length; j++){
                if(!visited[i][j] && grid[i][j] == 1){
                    noOfLandCells += bfs(visited, grid, i, j);
                }
            }
        }
        return noOfLandCells;
    }

    public int bfs(boolean[][] visited, int[][] grid, int i, int j){
        Queue<int[]> q = new ArrayDeque<>();
        int[][] directions = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        int result = 0;
        boolean touchesBoundary = false;

        q.add(new int[] {i, j});
        visited[i][j] = true;

        while(!q.isEmpty()){
            int[] node = q.poll();
            int r = node[0];
            int c = node[1];
            if(touchesBoundary == false) result += 1;

            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if(nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length){
                    touchesBoundary = true;
                    result = 0;
                }
                else if(!visited[nr][nc] && grid[nr][nc] == 1){
                    visited[nr][nc] = true;
                    q.add(new int[] {nr, nc});
                }
            }
        }

        return result;
    }
}