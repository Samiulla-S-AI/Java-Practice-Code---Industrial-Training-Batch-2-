//Matrix Multiplication
import java.util.Scanner;
class Main26{
    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.in);
         System.out.println("Enter the number of rows and columns for first matrix:");
        int a,b,c,d;
        int e,f,g,h;
        int m1,m2,m3,m4,m5,m6,m7;
        int c11,c12,c21,c22;
        a = sc.nextInt();
        b = sc.nextInt();  
        c= sc.nextInt();
        d= sc.nextInt();
        e= sc.nextInt();
        f= sc.nextInt();
        g= sc.nextInt();
        h= sc.nextInt();
        c1 = m1+m4-m5+m7;
        c2 = m3+m5;
        c3 = m2+m4;
        c4 = m1-m2+m3+m6;
        System.out.println("Resultant matrix:");
        System.out.println(c11+" "+c12);
        System.out.println(c21+" "+c22);
        
        
    } 
}
