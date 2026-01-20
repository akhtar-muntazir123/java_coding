import java.util.*;

class Graph {
    private final Map<Integer, List<Integer>> adjacencyList = new HashMap<>();

    public void addNode(int node) {
        adjacencyList.putIfAbsent(node, new ArrayList<>());
    }

    public void addUndirectedEdge(int a, int b) {
        adjacencyList.get(a).add(b);
        adjacencyList.get(b).add(a);
    }

    public List<Integer> neighbours(int node) {
        return adjacencyList.get(node);
    }

    public int size() {
        return adjacencyList.size();
    }

    public void printGraph() {
        for (var entry : adjacencyList.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

public class Dfs_Traversal {
    public static void main(String[] args) {
        Graph g = new Graph();
        g.addNode(1);
        g.addNode(2);
        g.addNode(3);
        g.addNode(4);
        g.addNode(5);
        g.addNode(6);

        g.addUndirectedEdge(1, 2);
        g.addUndirectedEdge(1, 3);
        g.addUndirectedEdge(2, 5);
        g.addUndirectedEdge(2, 6);
        g.addUndirectedEdge(3, 4);

        boolean[] vis = new boolean[g.size() + 1]; // 1-based

        System.out.print("DFS: ");
        dfs(g, 1, vis);
        System.out.println();

        g.printGraph();
    }

    public static void dfs(Graph g, int node, boolean[] vis) {
        vis[node] = true;
        System.out.print(node + " -> ");
        for (int nbr : g.neighbours(node)) {
            if (!vis[nbr]) {
                dfs(g, nbr, vis);
            }
        }
    }
}
