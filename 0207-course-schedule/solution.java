class Solution {
    public boolean canFinish(int n, int[][] req) {
        List<Integer>[] adj =new List[n];
        int[] indeg = new int[n];
        List<Integer> ans = new ArrayList<>();
        for(int p[] : req)
        {
            int course = p[0];
            int pre = p[1];
            if(adj[pre] == null)
                    adj[pre] = new ArrayList<>();
            adj[pre].add(course);
            indeg[course]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0 ; i < n ; i++)
        {
            if(indeg[i] == 0)
                q.add(i);
        }
        while(!q.isEmpty())
        {
            int cur = q.poll();
            ans.add(cur);
            if(adj[cur] != null)
            {
                for(int next : adj[cur])
                {
                    indeg[next]--;
                    if(indeg[next] == 0 )
                        q.add(next);
                }
            }
        }
        return ans.size()==n;
    }
}
