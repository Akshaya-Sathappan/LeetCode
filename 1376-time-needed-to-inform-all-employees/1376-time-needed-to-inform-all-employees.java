class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<List<Integer>> list = new ArrayList<>();
        int maxTime = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            list.add(new ArrayList<>());
        }

        for(int j = 0; j < n; j++){
            if(manager[j] != -1){
                list.get(manager[j]).add(j);
            }
        }

        Queue<int[]> q = new ArrayDeque<>();

        q.add(new int[] {headID, 0});

        while(!q.isEmpty()){
            int[] a = q.poll();
            int emp = a[0];
            int time = a[1];

            maxTime = Math.max(maxTime, time);

            for(int nei : list.get(emp)){
                q.add(new int[] {nei, time + informTime[emp]});
            }
        }

        return maxTime;
    }
}