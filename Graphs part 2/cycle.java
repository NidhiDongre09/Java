import java.util.ArrayList;

public class cycle {
    static class Edge {
        int src;
        int dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;

        }
    }
    
    public static void creategraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        // graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        // graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));

    }

    //O(E+V)
    public static boolean detectcycle(ArrayList<Edge>[] graph) {
        boolean[] visited=new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                if (detectcyclesutil(graph, i, visited, -1)) {
                    return true;
                    //cycle detected in one of the parts
                }
            }
        }
        return false;
    }

    //O(V+E)
    public static boolean detectcyclesutil(ArrayList<Edge>[] graph, int cur, boolean[] visited,int par) {
        //visit 
        visited[cur] = true;
        for (int i = 0; i < graph[cur].size(); i++) {
            Edge e = graph[cur].get(i);

            //case 3
            if (!visited[e.dest]) {
                if(detectcyclesutil(graph, e.dest, visited, cur)){
                     return true;
                }
               
            }

            //case 1
            else if (visited[e.dest] && e.dest != par) {
                return true;
            }
            //case 2->do nothing->contine

        }
        return false;
    }
    
    public static void main(String[] args) {
        int v = 5;        
        ArrayList<Edge>[] graph = new ArrayList[v];
        creategraph(graph);
        System.out.println(detectcycle(graph));
    }
}
