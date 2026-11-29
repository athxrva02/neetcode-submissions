class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++) { // build adjacency list
            adj.add(new ArrayList<>());
        }

        for(int[] edge: times) { // u -> v at weight w
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v,w});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]); // minimum arrival order

        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0; // source is 0
        pq.offer(new int[]{0,k});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int dis = curr[0];
            int node = curr[1];

            if(dis > dist[node]) continue; // old stuff we don't care about

            for(int[] it: adj.get(node)) { // for each neighbor, did we find fastest path?
                int adjNode = it[0];
                int wt = it[1];

                if(dis + wt < dist[adjNode]) { // did we find faster path?
                    dist[adjNode] = dis + wt;
                    pq.offer(new int[]{dist[adjNode], adjNode});// yes. put back in queue to tell others.
                }
            }
        }

        int ans = 0;
        for(int i = 1; i <= n; i++) {
            if(dist[i] == Integer.MAX_VALUE) return -1;
            ans = Math.max(ans, dist[i]); // need max network delay
        }

        return ans;
    }
}