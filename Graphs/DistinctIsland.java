import java.util.HashSet;

public class DistinctIsland {

    public static int numIslands(char[][] grid) {
        HashSet<String> set = new HashSet<>();
        int islandCount = 0;
        if (grid == null)
            return 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    // island found
                    islandCount++;
                    set.add(changeLandToWater(grid, i, j, "X") + " ");
                }
            }
        }
        System.out.println(set);

        return set.size();
    }

    static String changeLandToWater(char grid[][], int i, int j, String s) {
        String st = "";
        // we have four base conditions or we acan say edge conditions
        // then we have a condition in which it will encounter 0 for all these
        // conditions it will just return

        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == '0')
            return "";

        st += s;
        grid[i][j] = '0';
        st += changeLandToWater(grid, i - 1, j, "U");// up
        st += changeLandToWater(grid, i, j + 1, "R");// right
        st += changeLandToWater(grid, i + 1, j, "D");// down
        st += changeLandToWater(grid, i, j - 1, "L");// left
        return st;
    }

    public static void main(String[] args) {
        char[][] grid = {
                { '1', '0', '1', '0', '1' },
                { '1', '0', '1', '0', '1' },
                { '0', '0', '0', '0', '0' },
                { '1', '0', '1', '0', '1' }
        };
        // Expected number of islands: 3
        // Shapes should differ in structure (L-shape, square, vertical, etc.)

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(numIslands(grid));
    }
}
