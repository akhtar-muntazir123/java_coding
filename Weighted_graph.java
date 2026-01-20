import java.util.*;

public class Weighted_graph {

    // Edge structure
    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    int V;
    ArrayList<ArrayList<Edge>> adj;

    // Constructor
    Weighted_graph(int V) {
        this.V = V;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Undirected weighted edge
    void addEdge(int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w));
    }

    // Print graph
    void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (Edge e : adj.get(i)) {
                System.out.print("(" + e.to + ", " + e.weight + ") ");
            }
            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {
        Weighted_graph g = new Weighted_graph(5);

        g.addEdge(0, 1, 10);
        g.addEdge(0, 4, 20);
        g.addEdge(1, 2, 30);
        g.addEdge(1, 3, 40);
        g.addEdge(3, 4, 50);

        g.printGraph();
    }
}
