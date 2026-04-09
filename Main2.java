import java.util.*;
class Main2{
    public static void main(String[] args){
        System.out.println("Enter the number of elements:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num[] = new int[5];
        for(int i = 0;i<n;i++){
            num[i]= sc.nextInt();
        }
        for(int i = 0;i<n-1;i++){
            for(int j = i+1;j<n;j++){
                
                    if(num[i]>num[j]){
                        if(num[i+1]>num[j+1]){
            System.out.println("It is Decending Order");
            break;
        }
        else{
            System.out.println("Mixed Order");
            break;
        
        }
                }
        else if(num[i]<num[j]){
            if(num[i+1]<num[j+1]){
                System.out.println("It is Ascending Order");
                break;
            }
            else{
                System.out.println("Mixed Order");
                break;
            }
        }
                
            }
        }
        
    }
}