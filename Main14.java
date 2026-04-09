//top to bottom - recursion
class Main14{
    static int dp[] = new int[10];
   static int sum(int n){
    if(n==0){
         return 0;
    }

    dp[n] = sum(n-1)+n;
    return dp[n];
    }
    public static void main(String[] args) {
       System.out.println(sum(5));
    } 
}