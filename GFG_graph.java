import java.util.*;

public class GFG_graph {

    public static void main(String args[]) {
        int m = 3, n = 4;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i <= m; i++) {
            adj.add(new ArrayList<Integer>());
        }
        // edge 1--2
        adj.get(1).add(2);
        adj.get(2).add(1);
        // edge 1--3
        adj.get(1).add(3);
        adj.get(3).add(1);

        for (int i = 0; i <= m; i++) {
            System.out.print(i + "->{ ");
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + " ");
            }
            System.out.print("}");
            System.out.println();
        }
    }
}
