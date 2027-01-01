class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] visited = new int[n];
        int[] pathvis = new int[n];

        for(int i = 0;i<n;i++){
            if(visited[i]==0){
                dfs(i,graph,visited,pathvis);
            }
        }
        List<Integer> safe = new ArrayList<>();
        for(int i = 0;i<n;i++){
            if(pathvis[i]==0){
                safe.add(i);
            }
        }
        return safe;
    }

    public boolean dfs(int node,int[][] graph,int[] visited,int[] pathvis){
        if(pathvis[node] == 1) return true;

        if(visited[node] == 1) return false;

        visited[node] = 1;
        pathvis[node] = 1;

        for(int neighbour : graph[node]){
            if(dfs(neighbour,graph,visited,pathvis)) return true;
        }
        pathvis[node] = 0;
        return false;
    }
}