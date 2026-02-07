import java.util.*;
public class undirectedandweightedgraph {
     public static class Edge{
        int source;
        int destination;
        int weight;
        public Edge(int s,int d,int w){
            this.source = s;
            this.destination = d;
            this.weight = w;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2,2));        // 0 connected to 2                 
        graph[1].add(new Edge(1, 2,10));        // 1 connected to 2              
        graph[1].add(new Edge(1, 3,-5));        // 1 connected to 3    
        graph[2].add(new Edge(2, 0,-1));        // 2 connected to 0    
        graph[2].add(new Edge(2, 1,3));        // 2 connected to 1    
        graph[2].add(new Edge(2, 3,2));        // 2 connected to 3    
        graph[3].add(new Edge(3, 1,1));        // 3 connected to 1    
        graph[3].add(new Edge(3, 2,-1));        // 3 connected to 2    
    }
    public static void main(String[] args) {
        int v = 4;
        ArrayList<Edge> graph[] = new ArrayList[v];
        createGraph(graph);
        for(int i=0;i<graph[2].size();i++){
            Edge e = graph[2].get(i);
            System.out.print("Destination "+e.destination+" Weight ");
            System.out.println(e.weight);
        }
    }
}
