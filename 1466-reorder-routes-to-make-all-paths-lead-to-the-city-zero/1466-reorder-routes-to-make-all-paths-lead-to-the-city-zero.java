class Solution {
    public int minReorder(int n, int[][] connections) {
        int count = 0;
        List<List<Integer>> adjList = new ArrayList<>();
        List<List<Integer>> incoming = new ArrayList<>();

        for(int i = 0; i < n; i++){
            adjList.add(new ArrayList<>());
            incoming.add(new ArrayList<>());
        }

        for(int j = 0; j < connections.length; j++){
            adjList.get(connections[j][0]).add(connections[j][1]);
            incoming.get(connections[j][1]).add(connections[j][0]);
        }

        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        q.add(0);
        visited[0] = true;

        while(!q.isEmpty()){
            int node = q.poll();

            for(int neighbors : adjList.get(node)){
                if(!visited[neighbors]){
                    count++;
                    visited[neighbors] = true;
                    q.add(neighbors);  
                }
            }

            for(int in : incoming.get(node)){
                if(!visited[in]){
                    visited[in] = true;
                    q.add(in);
                }
            }
        }

        return count;
    }
}