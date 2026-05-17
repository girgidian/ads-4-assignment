import java.util.*;

public class Graph {
    private Map<Integer, List<Integer>> adjList;
    private int numVertices;

    public Graph() {
        this.adjList = new HashMap<>();
        this.numVertices = 0;
    }

    public void addVertex(Vertex v) {
        adjList.putIfAbsent(v.getId(), new ArrayList<>());
        numVertices++;
    }

    public void addEdge(int from, int to) {
        // Проверка на существование вершин (для надежности)
        if (adjList.containsKey(from) && adjList.containsKey(to)) {
            adjList.get(from).add(to);
            // Для неориентированного графа раскомментируйте строку ниже:
            // adjList.get(to).add(from);
        }
    }

    public void printGraph() {
        for (var entry : adjList.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // BFS - Breadth-First Search
    public void bfs(int start) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            if (numVertices <= 10) System.out.print(current + " "); // Печать только для маленьких

            for (int neighbor : adjList.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    // DFS - Depth-First Search
    public void dfs(int start) {
        Set<Integer> visited = new HashSet<>();
        dfsRecursive(start, visited);
    }

    private void dfsRecursive(int current, Set<Integer> visited) {
        visited.add(current);
        if (numVertices <= 10) System.out.print(current + " ");

        for (int neighbor : adjList.getOrDefault(current, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }
}