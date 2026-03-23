import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class DijkstraImplementation {
    // https://www.geeksforgeeks.org/dsa/dijkstras-shortest-path-algorithm-greedy-algo-7/
    public static ArrayList<Integer> dijkstra(ArrayList<ArrayList<int[]>> adj, int src) {
        // number of vertices of graph
        int V = adj.size();
        // priority queue storing (distance, node) AND sorting the queue by distance
        // note that while the priority queue stores pairs of (distance, node), the ArrayList<int[]> adj stores pairs of (node, weight)
        // it's a MIN-heap! When you pop off pq it's giving the node with the smallest distance
        // that's how you should traverse a graph using a "known-distance-path" table too
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // array recording distance
        int[] dist = new int[V];
        // fill distance array with initial values
        Arrays.fill(dist, -1);
        // the starting node would obviously have distance 0
        dist[src] = 0;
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
            int d = top[0]; // distance of the first node
            int u = top[1]; // node of the first node
            // This algorithm does NOT prevent revisiting nodes!
            // if this distance is not the latest shortest one, skip it */
            if (d > dist[u]) continue;
            // explore adjacent nodes
            for (int[] p : adj.get(u)) {
                int v = p[0]; // distance of neighbor
                int w = p[1]; // weight of path to neighbor
                // if we found a shorter path to v through u, update it
                if (dist[v] == -1 || dist[u] + w < dist[v]) {
                    // new distance would be the current node's distance + the weight of the edge going from the current node to the neighbor v
                    dist[v] = dist[u] + w;
                    // insert the neighbor into the priority queue
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        // return an ArrayList of final distances
        ArrayList<Integer> result = dijkstra(adj, src);
        for (int d : result) {
            System.out.print(d + "");
        }
        System.out.println();
        return result;
    }
}