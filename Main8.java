// sample input gte number and add only by leaving smallesta dn lasrgest number
import java.util.*;

class Main6{
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int[] arr = new int[n];
      for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
      }
      Arrays.sort(arr);
      int sum = 0;
      for(int i = 1;i<n-1;i++)
        {
            sum+=arr[i];
        }
        System.out.println("Sum is: "+sum);
    } 
}