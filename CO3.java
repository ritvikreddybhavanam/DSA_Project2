import java.util.*;

public class CO3 {

    static class Edge {
        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    static int V = 6;
    static ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
    static ArrayList<Edge> edges = new ArrayList<>();

    // Add citation/reference
    static void addEdge(int u, int v) {
        graph.get(u).add(v);
    }

    // BFS
    static void BFS(int start) {
        boolean visited[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("Related Books (BFS): ");

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int nbr : graph.get(node)) {
                if (!visited[nbr]) {
                    visited[nbr] = true;
                    q.add(nbr);
                }
            }
        }
        System.out.println();
    }

    // DFS for cycle detection
    static boolean dfsCycle(int node,
                            boolean visited[],
                            boolean recStack[]) {

        visited[node] = true;
        recStack[node] = true;

        for (int nbr : graph.get(node)) {

            if (!visited[nbr] &&
                    dfsCycle(nbr, visited, recStack))
                return true;

            else if (recStack[nbr])
                return true;
        }

        recStack[node] = false;
        return false;
    }

    static void detectCycle() {

        boolean visited[] = new boolean[V];
        boolean recStack[] = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (dfsCycle(i, visited, recStack)) {
                System.out.println("Cycle Detected in Citation Network");
                return;
            }
        }

        System.out.println("No Cycle Detected");
    }

    // MST using Prim's Algorithm
    static void MST() {

        int matrix[][] = {
                {0, 4, 3, 0, 0, 0},
                {4, 0, 2, 5, 0, 0},
                {3, 2, 0, 7, 8, 0},
                {0, 5, 7, 0, 6, 4},
                {0, 0, 8, 6, 0, 1},
                {0, 0, 0, 4, 1, 0}
        };

        int parent[] = new int[V];
        int key[] = new int[V];
        boolean mstSet[] = new boolean[V];

        Arrays.fill(key, Integer.MAX_VALUE);

        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < V - 1; count++) {

            int min = Integer.MAX_VALUE;
            int u = -1;

            for (int v = 0; v < V; v++) {
                if (!mstSet[v] && key[v] < min) {
                    min = key[v];
                    u = v;
                }
            }

            mstSet[u] = true;

            for (int v = 0; v < V; v++) {

                if (matrix[u][v] != 0 &&
                        !mstSet[v] &&
                        matrix[u][v] < key[v]) {

                    parent[v] = u;
                    key[v] = matrix[u][v];
                }
            }
        }

        System.out.println("\nMinimum Spanning Tree:");

        int total = 0;

        for (int i = 1; i < V; i++) {
            System.out.println(
                    parent[i] + " - " + i +
                            " Weight: " +
                            matrix[i][parent[i]]
            );

            total += matrix[i][parent[i]];
        }

        System.out.println("Total MST Cost = " + total);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < V; i++)
            graph.add(new ArrayList<>());

        while (true) {

            System.out.println("\n===== LibraryNet CO3 =====");
            System.out.println("1. Add Book Citation");
            System.out.println("2. Explore Related Books (BFS)");
            System.out.println("3. Detect Citation Cycles (DFS)");
            System.out.println("4. Knowledge Graph Optimization (MST)");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Source Book ID (0-5): ");
                    int u = sc.nextInt();

                    System.out.print("Referenced Book ID (0-5): ");
                    int v = sc.nextInt();

                    addEdge(u, v);

                    System.out.println("Citation Added");
                    break;

                case 2:

                    System.out.print("Start Book ID: ");
                    int start = sc.nextInt();

                    BFS(start);
                    break;

                case 3:

                    detectCycle();
                    break;

                case 4:

                    MST();
                    break;

                case 5:

                    System.out.println("Exiting...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}