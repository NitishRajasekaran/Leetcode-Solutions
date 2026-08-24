class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
     boolean[] vis = new boolean[rooms.size()];
     dfs(0, rooms , vis);
     for(boolean b : vis)
     {
        if(!b)
            return false;
     }
     return true;
    }

    public void dfs(int n , List<List<Integer>> rooms , boolean[] vis)
    {
        vis[n] = true;
        for(int x : rooms.get(n))
        {
            if(!vis[x])
                dfs(x , rooms , vis);
        }
    }
}
