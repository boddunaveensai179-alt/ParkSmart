package graphs;

public class BellmanFord {

    public void bellmanFord(int graph[][], int src) {

        int V = graph.length;
        int dist[] = new int[V];

        for(int i = 0; i < V; i++)
            dist[i] = 99999;

        dist[src] = 0;

        for(int k = 1; k < V; k++) {

            for(int i = 0; i < V; i++) {

                for(int j = 0; j < V; j++) {

                    if(graph[i][j] != 0 &&
                       dist[i] != 99999 &&
                       dist[i] + graph[i][j] < dist[j]) {

                        dist[j] = dist[i] + graph[i][j];
                    }
                }
            }
        }

        System.out.println("Bellman Ford Result");

        for(int i = 0; i < V; i++)
            System.out.println("Vertex " + i +
                    " Distance = " + dist[i]);
    }
}