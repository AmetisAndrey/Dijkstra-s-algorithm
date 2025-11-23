
import java.util.*;

/**
 * Класс графа на основе матрицы смежности.
 * Поддерживает алгоритм Дейкстры для поиска кратчайших путей.
 */
public class GraphWithMatrix {
        private final int[][] adjacencyMatrix;
        private final int vertexCount;

        public GraphWithMatrix(int vertexCount) {
                this.vertexCount = vertexCount;
                this.adjacencyMatrix = new int[vertexCount][vertexCount];

                // Инициализируем матрицу бесконечностями
                for (int i = 0; i < vertexCount; i++) {
                        Arrays.fill(adjacencyMatrix[i], Integer.MAX_VALUE);
                        adjacencyMatrix[i][i] = 0; // расстояние до себя = 0
                }
        }

        /** Добавить ребро с весом */
        public void addEdge(int from, int to, int weight) {
                if (weight < 0)
                        throw new IllegalArgumentException("Вес ребра не может быть отрицательным");
                adjacencyMatrix[from][to] = weight;
                adjacencyMatrix[to][from] = weight; // если граф неориентированный
        }

        /**
         * Алгоритм Дейкстры.
         * Возвращает объект DijkstraResult, содержащий массив расстояний и пути.
         */
        public DijkstraResult dijkstra(int source) {
                int[] dist = new int[vertexCount];
                int[] prev = new int[vertexCount];
                boolean[] visited = new boolean[vertexCount];

                Arrays.fill(dist, Integer.MAX_VALUE);
                Arrays.fill(prev, -1);
                dist[source] = 0;

                // Очередь с приоритетом по текущей длине пути
                PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
                pq.offer(new int[]{source, 0});

                while (!pq.isEmpty()) {
                        int[] node = pq.poll();
                        int u = node[0];
                        if (visited[u]) continue;
                        visited[u] = true;

                        for (int v = 0; v < vertexCount; v++) {
                                if (adjacencyMatrix[u][v] != Integer.MAX_VALUE && !visited[v]) {
                                        int newDist = dist[u] + adjacencyMatrix[u][v];
                                        if (newDist < dist[v]) {
                                                dist[v] = newDist;
                                                prev[v] = u;
                                                pq.offer(new int[]{v, newDist});
                                        }
                                }
                        }
                }

                return new DijkstraResult(dist, prev, source);
        }
}
