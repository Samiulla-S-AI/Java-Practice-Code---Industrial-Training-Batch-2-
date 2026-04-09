/*import java.util.*;
class Main{
    public static void main(String[] args){ 
        Scanner sc = new Scanner(System.in);    
        //Get the Binary number from user to decimal number
        System.out.println("Enter a binary number:");
        int binarynum[] = new int[4];
        int a,b,c,d;
        for(int i=0;i<4;i++){
            binarynum[i] = sc.nextInt();
            
        }
        if(binarynum[0]==1) {
                a=1;
            }
            else {
                a=0;
            } a=1;
            if(binarynum[1]==1) {
                b=2;
            }
            else {
                b=0;
            }
            if(binarynum[2]==1) {
                c=4;
            }
            else {
                c=0;
            }
            if(binarynum[3]==1) {
                d=8;
            }
            else {
                d=0;
            }
        
        int decimalnum = a+b+c+d;
        System.out.println("The decimal number is: " + decimalnum);

    }} */
import java.util.*;
class Main4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num[] = new int[n];
        for(int i = 0;i<n;i++){
            num[i]= sc.nextInt();
        }
         
        int a=1,result=0;
        for(int i = num.length-1;i>0;i--){
           if(num[i]==1){
                 result+=a; }
              a*=2;
        }
        System.out.println(result);
           }
        }
