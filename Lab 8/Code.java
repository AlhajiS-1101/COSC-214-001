import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;

public class Code {

    public static Map<String, List<String>> buildGraphUVWXYZ() {
        Map<String, List<String>> graph = new HashMap<>();
        for (String node : new String[]{"U", "V", "W", "X", "Y", "Z"}) {
            graph.put(node, new ArrayList<>());
        }

        addUndirectedEdge(graph, "V", "U");
        addUndirectedEdge(graph, "V", "Z");
        addUndirectedEdge(graph, "V", "V"); // self-loop: adds V twice
        addUndirectedEdge(graph, "Z", "W");
        addUndirectedEdge(graph, "Z", "X");
        addUndirectedEdge(graph, "W", "X");
        addUndirectedEdge(graph, "U", "W");
        addUndirectedEdge(graph, "W", "Y");
        addUndirectedEdge(graph, "U", "Y");

        return graph;
    }

    private static void addUndirectedEdge(Map<String, List<String>> graph, String u, String v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    public static void printAdjList(Map<String, List<String>> graph) {
        for (String node : new TreeMap<>(graph).keySet()) {
            System.out.println(node + " -> " + graph.get(node));
        }
    }

    public static Map<Integer, List<Integer>> buildGraph(int[][] edges) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            graph.putIfAbsent(u, new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        return graph;
    }

    public static void bfs(Map<Integer, List<Integer>> graph, int start) {
        if (!graph.containsKey(start)) return;

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start); // mark when discovered
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    public static int[][] buildMatrix(int[][] edges, int n) {
        int[][] matrix = new int[n][n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            matrix[u][v] = 1;
            matrix[v][u] = 1;
        }
        return matrix;
    }

    public static int degree(int[][] matrix, int node) {
        int count = 0;
        for (int j = 0; j < matrix.length; j++) {
            count += matrix[node][j];
        }
        return count;
    }

    public static Map<Integer, List<Integer>> matrixToAdjList(int[][] matrix) {
        int n = matrix.length;
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for (int i = 0; i < n; i++) {
            List<Integer> neighbors = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    neighbors.add(j);
                }
            }
            graph.put(i, neighbors);
        }
        return graph;
    }

    public static void main(String[] args) {
        // 1. Test UVWXYZ Graph
        System.out.println("--- UVWXYZ Adjacency List ---");
        Map<String, List<String>> letterGraph = buildGraphUVWXYZ();
        printAdjList(letterGraph);

        // 2. Test Integer Graph, Matrix, Degree, and BFS
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        int n = 4;

        System.out.println("\n--- BFS starting from 0 ---");
        Map<Integer, List<Integer>> numGraph = buildGraph(edges);
        bfs(numGraph, 0);

        int[][] matrix = buildMatrix(edges, n);
        System.out.println("\nDegree of node 0: " + degree(matrix, 0));

        System.out.println("\n--- Matrix Converted Back to Adj List ---");
        Map<Integer, List<Integer>> convertedGraph = matrixToAdjList(matrix);
        System.out.println(convertedGraph);
    }
}
