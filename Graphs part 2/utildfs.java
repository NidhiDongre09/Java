import java.util.ArrayList;

public class utildfs {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;

        }
    }
    
    public static void creategraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(34, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }


    public static void dfs(ArrayList<Edge>[] graph) {
        boolean[] visited=new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                dfsutil(graph, i, visited);
            }
        }
    }

    //O(V+E)
    public static void dfsutil(ArrayList<Edge>[] graph, int cur, boolean[] visited) {
        //visit 
        System.out.println(cur + " ");
        visited[cur] = true;
        for (int i = 0; i < graph[cur].size(); i++) {
            Edge e = graph[cur].get(i);
            if (!visited[e.dest]) {
                dfsutil(graph, e.dest, visited);
            }
        }
    }
    
    public static void main(String[] args) {
        int v = 7;
        
        ArrayList<Edge>[] graph = new ArrayList[v];
        boolean visited[] = new boolean[graph.length];
        creategraph(graph);
       
    }
}
