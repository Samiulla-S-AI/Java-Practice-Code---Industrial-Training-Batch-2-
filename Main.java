import java.util.*;
class Main{
    public static void main(String[] args){
           System.out.println("Enter number of Charcater to sum:");
           Scanner sc =new Scanner(System.in);
           int num = sc.nextInt();
           int sum = 0;
           for(int i=1;i<=num;i++){
            char ch = sc.next().charAt(0);
            int acsii = (int) ch - 96;
            sum += acsii;
            
           }
           System.out.println("Sum of character is "+sum);
    }
}