class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] prerequisite : prerequisites){
            int a = prerequisite[0];
            int b = prerequisite[1];

            adj.get(b).add(a);
        }

        int[] visited = new int[numCourses];
        int[] pathvis = new int[numCourses];

        for(int i = 0;i<numCourses;i++){
            if(visited[i]==0){
                if(dfs(i,adj,visited,pathvis)) return false;
            }
        }
        return true;
    }
    public boolean dfs(int node,List<List<Integer>> adj,int[] visited,int[] pathvis){
        if(pathvis[node] == 1) return true;

        if(visited[node] == 1) return false;

        visited[node] = 1;
        pathvis[node] = 1;

        for(int neighbour : adj.get(node)){
            if(dfs(neighbour,adj,visited,pathvis)) return true;
        }
        pathvis[node] = 0;
        return false;
    }
    
    
}