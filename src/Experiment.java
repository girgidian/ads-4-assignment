import java.util.Random;

public class Experiment {

    public static Graph generateRandomGraph(int size) {
        Graph g = new Graph();
        for (int i = 0; i < size; i++) g.addVertex(new Vertex(i));

        Random rand = new Random();
        // Добавляем случайные ребра (примерно по 2 на вершину)
        for (int i = 0; i < size * 2; i++) {
            g.addEdge(rand.nextInt(size), rand.nextInt(size));
        }
        return g;
    }

    public static void runTraversals(Graph g, String label) {
        System.out.println("\n--- Testing Graph: " + label + " ---");

        // BFS Test
        long startBfs = System.nanoTime();
        g.bfs(0);
        long endBfs = System.nanoTime();

        // DFS Test
        long startDfs = System.nanoTime();
        g.dfs(0);
        long endDfs = System.nanoTime();

        System.out.println("\nResults for " + label + ":");
        System.out.println("BFS Time: " + (endBfs - startBfs) + " ns");
        System.out.println("DFS Time: " + (endDfs - startDfs) + " ns");
    }
}