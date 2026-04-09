//Graph Coloring problem
import java.util.*;
public class Main30 {
    public static void main(String[] args) {
        int graph[][] = {
            {0,1,1},
            {1,0,1},
            {1,1,0}
        };
        int m = 3; // number of colors
        int color[] = new int[graph.length];
        Arrays.fill(color, 0);
        if(graphColoring(graph, m, color, 0)){
            System.out.println("Solution Exists");
            for(int i=0;i<color.length;i++){
                System.out.print(color[i]+" ");
            }
        }
        else{
            System.out.println("Solution Not Exists");
        }
    }
    static boolean graphColoring(int graph[][], int m, int color[], int v){
        if(v==graph.length){
            return true;
        }
        for(int c=1;c<=m;c++){
            if(isSafe(graph, color, v, c)){
                color[v] = c;
                if(graphColoring(graph, m, color, v+1)){
                    return true;
                }
                color[v] = 0;
            }
        }
        return false;
    }
    static boolean isSafe(int graph[][], int color[], int v, int c){
        for(int i=0;i<graph.length;i++){
            if(graph[v][i]==1 && color[i]==c){
                return false;
            }
        }
        return true;
    }
}
