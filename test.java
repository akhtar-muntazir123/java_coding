import java.util.*;

public class test {
    public static void main(String args[]) {
        int n = 10; // number of nodes
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        Queue<Integer> bfs = new LinkedList<>();// used for bfs
        Stack<Integer> dfs = new Stack<>();
        boolean vis[] = new boolean[n];
        boolean visited[] = new boolean[n];

        // initialize adjacency list
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        // // 1--0
        // adj.get(0).add(1);
        // adj.get(1).add(0);
        // // 1--2
        // adj.get(2).add(1);
        // adj.get(1).add(2);

        // // 0--3
        // adj.get(0).add(3);
        // adj.get(3).add(0);

        // // 2--5
        // adj.get(2).add(5);
        // adj.get(5).add(2);

        // 0--1
        adj.get(0).add(1);
        adj.get(1).add(0);

        // 0--2
        adj.get(0).add(2);
        adj.get(2).add(0);

        // 1--3
        adj.get(1).add(3);
        adj.get(3).add(1);

        // 1--4
        adj.get(1).add(4);
        adj.get(4).add(1);

        // 2--5
        adj.get(2).add(5);
        adj.get(5).add(2);

        // BFS traversal
        bfs.add(0);
        vis[0] = true;
        System.out.println("BFS traversal");
        while (!bfs.isEmpty()) {
            int node = bfs.poll();
            System.out.print(node);
            // neighbour nodes
            for (int neighbour : adj.get(node)) {
                if (!vis[neighbour]) {
                    bfs.add(neighbour);
                    vis[neighbour] = true;
                }
            }
        }
        System.out.println();

        // dfs traversal
        dfs.add(0);
        visited[0] = true;
        System.out.println("DFS traversal");
        while (!dfs.isEmpty()) {
            int node = dfs.pop();
            System.out.print(node + " ");
            // check neighbour nodes
            for (int neighbour : adj.get(node)) {
                if (!visited[neighbour]) {
                    dfs.push(neighbour);
                    visited[neighbour] = true;
                }

            }
        }

        System.out.println("Printing");
        for (int i = 0; i < adj.size(); i++) {
            System.out.print(i + "->");
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j));
            }
            System.out.println();
        }

    }
}
