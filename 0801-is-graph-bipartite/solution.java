class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colors = new int[n];			
        Arrays.fill(colors,-1); 
        for(int i = 0 ; i < n ; i++)
        {
            if(colors[i] == -1)
            if(!bfs(colors,i,graph))
                return false;
        }
        return true;
    }
    
    public boolean bfs(int[] colors , int node , int[][] graph) {
       Queue<Integer> q = new LinkedList<>();
       q.add(node);
       colors[node] = 0;
       while(!q.isEmpty())
       {
            int cur = q.poll();
            for(int neigh : graph[cur])
            {
                if(colors[neigh] == colors[cur])
                    return false;
                else if(colors[neigh] == -1)
                {
                    colors[neigh] = 1-colors[cur];
                    q.offer(neigh); 
                }
            }
       }
       return true;
    }
}
