import java.util.*;


public class DijkstraResult {

    private final int[] dist;
    private final int[] prev;
    private final int source;

    public DijkstraResult(int[] dist, int[] prev, int source) {
        this.dist = dist;
        this.prev = prev;
        this.source = source;
    }

    public int getDistance(int vertex) {
        return dist[vertex];
    }

    public List<Integer> getPath(int target) {
        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = prev[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        if (path.get(0) != source) return Collections.emptyList();
        return path;
    }

    public void printAllPaths() {
        System.out.println("Кратчайшие пути от вершины " + source + ":");
        for (int v = 0; v < dist.length; v++) {
            if (dist[v] == Integer.MAX_VALUE) {
                System.out.printf("→ %d : недостижима%n", v);
            } else {
                System.out.printf("→ %d : расстояние = %d, путь = %s%n",
                        v, dist[v], getPath(v));
            }
        }
    }
}

