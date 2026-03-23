import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class PrimImplementation {
    // https://www.geeksforgeeks.org/dsa/dijkstras-shortest-path-algorithm-greedy-algo-7/
    /*
     * Dijkstra's algorithm is very similar to Prim's. The biggest difference is
     * their way of looking at the distance. Dijkstra is concerned with the total
     * distance from the starting node to each node, while Prim wants the lowest edge
     * from an unknown node to a fringe node.
     */
    public static ArrayList<Integer> prim(ArrayList<ArrayList<int[]>> adj, int src) {
        // number of vertices of graph
        int V = adj.size();
        // priority queue storing (edgeWithSmallestWeightSoFar, node) AND sorting the queue by edgeWithSmallestWeightSoFar
        // note that while the priority queue stores pairs of (edgeWithSmallestWeightSoFar, node)
        // the ArrayList<int[]> adj stores pairs of (neighbor, weight)
        // it's a MIN-heap! When you pop off pq it's giving the edge with smallest weight
        // that's how you should traverse a graph using a "known-distance-path" table too
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // different!! array recording the smallest edge weight we've seen so far that connects v to MST
        int[] key = new int[V];
        // fill distance array with initial values
        Arrays.fill(key, Integer.MAX_VALUE);
        // the starting node would obviously have distance 0
        key[src] = 0;
        // different!! Prim can't visit the same node twice
        boolean[] inMST = new boolean[V];
        // insert the starting node into the priority queue
        pq.offer(new int[]{0, src});
        // process the queue until all reachable vertices are explored
        while (!pq.isEmpty()) {
            // get the node with the smallest distance
            /*
             * in terms of the "known-distance-path" table, this is the node that we will be exploring first among all the rows
             * of nodes that haven't been marked as known
             */
            int[] top = pq.poll();
            int d = top[0]; // edgeWithSmallestWeightSoFar of the first node
            int u = top[1]; // node of the first node
            // if this distance is not the latest shortest one, skip it */
            if (inMST[u]) continue;
            inMST[u] = true;
            // explore adjacent nodes
            for (int[] p : adj.get(u)) {
                int v = p[0]; // neighbor node
                int w = p[1]; // weight of path to neighbor
                // if we found a shorter path to v through u, update it
                if (!inMST[v] && w < key[v]) {
                    key[v] = w;
                    // insert the neighbor into the priority queue
                    pq.offer(new int[]{key[v], v});
                }
            }
        }
        // return an ArrayList of final distances
        ArrayList<Integer> result = new ArrayList<>();
        for (int k : key) {
            result.add(k);
        }
        return result;
    }
}