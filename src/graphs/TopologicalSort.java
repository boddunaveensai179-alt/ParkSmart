package graphs;

import java.util.*;

public class TopologicalSort {

    public void topoSort(int graph[][]) {

        int V = graph.length;
        int indegree[] = new int[V];

        for(int i=0;i<V;i++)
            for(int j=0;j<V;j++)
                if(graph[i][j]==1)
                    indegree[j]++;

        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<V;i++)
            if(indegree[i]==0)
                q.add(i);

        System.out.print("Topological Order: ");

        while(!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for(int i=0;i<V;i++) {

                if(graph[node][i]==1) {

                    indegree[i]--;

                    if(indegree[i]==0)
                        q.add(i);
                }
            }
        }

        System.out.println();
    }
}