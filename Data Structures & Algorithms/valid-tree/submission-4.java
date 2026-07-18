class Solution {
    public boolean dfs(int node, int par, int n, Set<Integer> vis,List<Integer> adj[]){
        vis.add(node);

        for(int nbr: adj[node]){
            if(!vis.contains(nbr)){
                if(!dfs(nbr,node,n,vis,adj)){
                    return false;
                }
            } else if(nbr != par) return false;
        }

        return true;
    }

    public boolean bfs(int n, Set<Integer> vis,List<Integer> adj[],Queue<int[]> q){

        while(!q.isEmpty()){
            int pair[] = q.poll();
            int node = pair[0];
            int par = pair[1];


            for(int nbr: adj[node]){
                if(nbr == par) continue;

                if(vis.contains(nbr)){
                    return false;
                }
                vis.add(nbr);
                q.offer(new int[]{nbr,node});
            }
        }

        return true;
    }
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1) return false;

        List<Integer> adj[] = new ArrayList[n];
        Set<Integer> vis = new HashSet<>();
        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
        }

        for(int edge[]: edges){
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
            adj[v].add(u);
        }

        q.offer(new int[]{0,-1});
        vis.add(0);
        // dfs(0,-1,n,vis,adj);
        bfs(n,vis,adj,q);

        return vis.size() == n;
    }
}
