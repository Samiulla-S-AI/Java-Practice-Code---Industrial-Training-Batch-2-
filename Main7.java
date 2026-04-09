
// Sample input 1,9 then it should return the count of the number between that except the 5 last digit number
import java.util.*;

class Main6{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       int count = 0;
       for(int i=a;i<=b;i++){
       String str = Integer.toString(i);
        if(!str.contains("5")){
        
            count++;
            System.out.print(i+",");
        }
       }
       System.out.println();
       System.out.println("Count is "+count);
    }
}