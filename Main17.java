
import java.util.Scanner;

//adjacency matrix in undirected graph
class Main17{
    public static class Graph{
         private static final int MAX = 100;
         private final int[][] matrix = new int[MAX][MAX];
         public void addEdge(int u, int v){
             matrix[u][v] = 1;
             matrix[v][u] = 1;
         }
 }

 public static void printGraph(Graph g, int vertices){
     for(int i=0;i<vertices;i++){   
            for(int j=0;j<vertices;j++){
                System.out.print(g.matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices:");
        int vertices = sc.nextInt();
        Graph g = new Graph();
        System.out.print("Enter the number of edges:");
        int edges = sc.nextInt();
        for(int i=0;i<edges;i++){
             System.out.print("Enter edge " + (i+1) + " (u v): ");
             int u = sc.nextInt();
             int v = sc.nextInt();
         g.addEdge(u, v);
         }
         printGraph(g, vertices);

    
    } 
}