class Solution {
    HashSet<Integer> vis ;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        HashMap<Integer , List<Integer>> graph = new HashMap<>();
        for(int[] edge : edges)
        {
            int u= edge[0];
            int v = edge[1];
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }
        vis = new HashSet<>();
        return dfs(source , destination , graph );
    }
    public boolean dfs(int node , int des , HashMap<Integer,List<Integer>> graph )
    {
        if(node == des)
            return true;
        vis.add(node);
        for(int neighbor : graph.getOrDefault(node , new ArrayList<>()))
        {
            if(!vis.contains(neighbor))
            if(dfs(neighbor , des ,graph ))
                return true;
        }
    return false;
    }
}
