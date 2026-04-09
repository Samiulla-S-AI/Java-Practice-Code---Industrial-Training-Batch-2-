//MST 

class Main23{
    public static void main(String[] args) {
       static final int V=3;

       int minKey(int key[],boolean mstSet[]){

        int min=Integer.MAX_VALUE,min_index=-1;

        for(int v=0;v<V;v++){
            if(mstSet[v]==false && key[v]<min){
                min=key[v];
                min_index=v;
            }
        }
        return min_index;
       }
         void primMST(int graph[][]){
          int parent[]=new int[V];
          int key[]=new int[V];
          boolean mstSet[]=new boolean[V];
    
          for(int i=0;i<V;i++){
                key[i]=Integer.MAX_VALUE;
                mstSet[i]=false;
          }
    
          key[0]=0;
          parent[0]=-1;
    
          for(int count=0;count<V-1;count++){
                int u=minKey(key,mstSet);
                mstSet[u]=true;
    
                for(int v=0;v<V;v++){
                 if(graph[u][v]!=0 && mstSet[v]==false && graph[u][v]<key[v]){
                      parent[v]=u;
                      key[v]=graph[u][v];
                 }
                }
          }
    
          System.out.println("Edge \tWeight");
          for(int i=1;i<V;i++){
                System.out.println(parent[i]+" - "+i+"\t"+graph[parent[i]][i]);
          }
         }
         public static void main(String[] args) {
            int graph[][] = new int[][] { { 0, 10, 20 },
                                            { 10, 0, 30 },
                                            { 20, 30, 0 } };
            Main23 t = new Main23();
            t.primMST(graph);
         }


    } 
}
