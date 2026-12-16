class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for (int edge[] : edges) { // : O(E) build undirected edges
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean visited[] = new boolean[n]; // : O(V) visited array
        int count = 0;

        for (int i = 0; i < n; i++) { // : O(V) scan each node
            if (!visited[i]) {
                dfs(adj, visited, i); // : traverse connected component
                count++;
            }
        }

        return count;
    }

    public void dfs(List<List<Integer>> adj, boolean visited[], int node){
        visited[node] = true;

        for(int neighbor : adj.get(node)){
            if(!visited[neighbor]){
                dfs(adj, visited, neighbor);
            }
        }
    }
}
