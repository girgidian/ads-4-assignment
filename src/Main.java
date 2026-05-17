public class Main {
    public static void main(String[] args) {
        // 1. Маленький граф (10)
        Graph small = Experiment.generateRandomGraph(10);
        System.out.println("Small Graph Structure:");
        small.printGraph();
        Experiment.runTraversals(small, "10 Vertices");

        // 2. Средний граф (30)
        Graph medium = Experiment.generateRandomGraph(30);
        Experiment.runTraversals(medium, "30 Vertices");

        // 3. Большой граф (100)
        Graph large = Experiment.generateRandomGraph(100);
        Experiment.runTraversals(large, "100 Vertices");
    }
}