public class Main {
    public static void main(String[] args) {
        GraphWithMatrix graph = new GraphWithMatrix(6);

        // Пример неориентированного графа
        graph.addEdge(0, 1, 7);
        graph.addEdge(0, 2, 9);
        graph.addEdge(0, 5, 14);
        graph.addEdge(1, 2, 10);
        graph.addEdge(1, 3, 15);
        graph.addEdge(2, 3, 11);
        graph.addEdge(2, 5, 2);
        graph.addEdge(3, 4, 6);
        graph.addEdge(4, 5, 9);

        int source = 0;
        DijkstraResult result = graph.dijkstra(source);
        result.printAllPaths();
    }
}
