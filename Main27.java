//Topological Order uing the arraylist<int[]> and queue 

class Main27{
    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of vertices and edges:");
        int v,e;
        v = sc.nextInt();
        e = sc.nextInt();
        ArrayList<int[]> adj = new ArrayList<>();
        for(int i=0;i<e;i++){
            int u = sc.nextInt();
            int w = sc.nextInt();
            adj.add(new int[]{u,w});
        }
        int[] indegree = new int[v];
        for(int[] edge : adj){
            indegree[edge[1]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<v;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node+" ");
            for(int[] edge : adj){
                if(edge[0]==node){
                    indegree[edge[1]]--;
                    if(indegree[edge[1]]==0){
                        q.add(edge[1]);
                    }
                }
            }
        }
    } 
}