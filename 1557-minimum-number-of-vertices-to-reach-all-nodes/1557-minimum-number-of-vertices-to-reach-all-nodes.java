class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        int[] indegree = new int[n];
        List<Integer> result = new ArrayList<>();

        for(int k = 0; k < edges.size(); k++){
            indegree[edges.get(k).get(1)]++;
        }

        for(int i = 0; i < n; i++){
            if(indegree[i] == 0){
                result.add(i);
            }
        }

        return result;
    }
}