class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections. reverseOrder());
        for(int[] i : matrix){
            for(int num : i){
                pq.offer(num);
                if(pq.size() > k){
                    pq.poll();
                }
            }
        }
        return pq.poll();
        
    }
}
