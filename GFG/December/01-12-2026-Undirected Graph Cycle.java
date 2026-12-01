
class Solution {

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                if (bfs(i, adj, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    boolean bfs(int start, ArrayList<ArrayList<Integer>> adj,
                boolean[] visited) {

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{start, -1});
        visited[start] = true;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int parent = curr[1];

            for (int next : adj.get(node)) {

                if (!visited[next]) {

                    visited[next] = true;
                    q.add(new int[]{next, node});

                } else if (next != parent) {

                    return true;
                }
            }
        }

        return false;
    }
}
