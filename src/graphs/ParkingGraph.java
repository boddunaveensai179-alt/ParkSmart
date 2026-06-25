// ==========================
// FILE: src/graphs/ParkingGraph.java
// ==========================

package graphs;

import java.util.*;

public class ParkingGraph {

    private final int vertices;

    private final LinkedList<Integer>[] adjList;

    public ParkingGraph(int vertices) {

        this.vertices = vertices;

        @SuppressWarnings("unchecked")
        LinkedList<Integer>[] temp = new LinkedList[vertices];
        adjList = temp;

        for (int i = 0; i < vertices; i++) {

            adjList[i] = new LinkedList<>();
        }
    }

    public void addEdge(int src, int dest) {

        adjList[src].add(dest);
        adjList[dest].add(src);
    }

    public void BFS(int start) {

        boolean visited[] = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;

        queue.add(start);

        while (!queue.isEmpty()) {

            start = queue.poll();

            System.out.print(start + " ");

            Iterator<Integer> i = adjList[start].listIterator();

            while (i.hasNext()) {

                int n = i.next();

                if (!visited[n]) {

                    visited[n] = true;

                    queue.add(n);
                }
            }
        }
    }

    public void DFSUtil(int v, boolean visited[]) {

        visited[v] = true;

        System.out.print(v + " ");

        Iterator<Integer> i = adjList[v].listIterator();

        while (i.hasNext()) {

            int n = i.next();

            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    public void DFS(int v) {

        boolean visited[] = new boolean[vertices];

        DFSUtil(v, visited);
    }
}