//interpolation search
import java.util.*;

class Main25{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int num[] = new int[n];
       for(int i=0;i<n;i++){
           num[i]=sc.nextInt();
       }
       int target = sc.nextInt();
       int low = 0;
       int high = n-1;
       while(low<=high && target>=num[low] && target<=num[high]){
           if(low==high){
               if(num[low]==target){
                   System.out.println("Element found at index: "+low);
                   return;
               }
               else{
                   System.out.println("Element not found");
                   return;
               }
           }
           int pos = low + ((high-low)*(target-num[low]))/(num[high]-num[low]);
           if(num[pos]==target){
               System.out.println("Element found at index: "+pos);
               return;
           }
           if(num[pos]<target){
               low = pos+1;
           }
           else{
               high = pos-1;
           }
       }
       System.out.println("Element not found");
    } 
}
