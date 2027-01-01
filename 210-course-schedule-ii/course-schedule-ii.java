class Solution {
    public int[] findOrder(int numC, int[][] prereq) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numC;i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numC];
        for(int[] pre : prereq){
            int course = pre[0];
            int prerequisite = pre[1];
            adj.get(prerequisite).add(course);
            indegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<numC;i++){
            if(indegree[i]==0) q.add(i);
        }
        int[] order = new int[numC];
        int index = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            order[index++] = curr;

            for(int nextC : adj.get(curr)){
                indegree[nextC]--;
                if(indegree[nextC]==0) q.add(nextC);
            }
        }
        return index == numC ? order : new int[0];
    }
}