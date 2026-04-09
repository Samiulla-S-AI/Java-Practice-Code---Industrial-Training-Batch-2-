//bottom to top - for loop

class Main15{
     
    static int sum(int n){
        
        for(int i=1;i<=n;i++){
            dp[i]=dp[i-1]+i;
        }
        return dp[n];
    }
    public static void main(String[] args) {
        int n=5;
         int dp[] = new int[n+1]; 
          dp[0]=0;
       System.out.println(sum(5));
    } 
}