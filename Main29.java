// To find graph is Hamiltonian Circuit Exist or Not

class Main29{
    public static void main(String[] args) {
        
       
        //3 rows 3 columns
        int graph[][] = {
            {0,1,1},
            {1,0,1},
            {1,1,0}
        };
       

        if(ishamiltonian(graph)){
            System.out.println("Hamiltonian Circuit Exist");
        }
        else{
            System.out.println("Hamiltonian Circuit Not Exist");
        }
    
    }
    static boolean ishamiltonian(int graph[][]){
        
        if(graph[0][1]==1 && graph[1][2]==1 && graph[2][0]==1){
            return true;
        }
        else{
            return false;
        }
    }

}
