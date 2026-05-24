class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source == destination)
        return true;
        Queue<Integer> q = new LinkedList<>();
        List<List<Integer>> l = new ArrayList<>(n);
        boolean[] vis = new boolean[n];
        for(int i = 0 ; i < n ; i++)
        l.add(new ArrayList<>());
         for(int[] num : edges)
        {
            int u =  num[0];
            int v = num[1];
            l.get(u).add(v);
            l.get(v).add(u);
        }
        q.add(source);
        vis[source] = true;
        while(!q.isEmpty())
        {
            int cur = q.poll();
            for(int ne : l.get(cur))
            {
                if (ne == destination)
                return true;
                if (!vis[ne])
                {
                    vis[ne] = true;
                    q.add(ne);
                }
            }
        }
        return false;
    }

}
