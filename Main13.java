import java.util.*;

class Main13{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number of activities:");
       int n = sc.nextInt();
       int start[] = new int[n];
       int finish[] = new int[n];
       for(int i=0;i<n;i++){
           System.out.print("Enter the start and finish time:");
           start[i]=sc.nextInt();
           finish[i]=sc.nextInt();
           System.out.println();

       }
       int lastIndex=finish[0];
       System.out.println("Activity 0: "+start[0]+","+finish[0]);
       for(int i=1;i<n;i++){
       if(start[i]>lastIndex){
                       System.out.println("Activity "+i+": "+start[i]+","+finish[i]);
        lastIndex=finish[i];
       }
       
       
       }
    } 
}