import java.util.*;
//count the signchange only
class Main6{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int num[] = new int[n];
       for(int i=0;i<n;i++){
           num[i]=sc.nextInt();
       }
       int count =0;
       for(int i=0;i<n-1;i++){
           if(num[i]==0){
            num[i]=1;
            num[i+1]=num[i+1]*-1;
           }
           if(num[i]*num[i+1]<0){
               count++;
           }
       }
       System.out.println("Count is: "+count);
    } 
}

