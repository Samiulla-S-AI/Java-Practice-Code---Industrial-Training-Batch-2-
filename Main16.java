import java.util.*;
import jdk.jfr.Percentage;
//apply the bubble sort algorithm to sort an array and do the fraction 
//Kanpsack problem and maximum capacity we can hold is given and we have to find the maximum profit 
//we can get by putting the items in the knapsack (weight,value) print before each input Scanner and
// also want to print the each item take percentage of the knapsack capacity with ratio 
class Main6{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
         System.out.print("Enter the number of items:");              
        int n = sc.nextInt();
        System.out.println();
        int weight[] = new int[n];
        int value[] = new int[n];       
        System.out.println("Enter the weights of the items:");
        for(int i=0;i<n;i++){
            System.out.print("Weight of item "+(i+1)+": ");
            weight[i]=sc.nextInt();
        }

        System.out.println("Enter the values of the items:");
        for(int i=0;i<n;i++){
            System.out.print("Value of item "+(i+1)+": ");
            value[i]=sc.nextInt();
        }
        System.out.print("Enter the capacity of the knapsack:");
        int capacity = sc.nextInt();
        double ratio[] = new double[n];
        for(int i=0;i<n;i++){
            ratio[i]=(double)value[i]/weight[i];
        }
            for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                if(ratio[j]<ratio[j+1]){
                    double temp=ratio[j];
                    ratio[j]=ratio[j+1];
                    ratio[j+1]=temp;
                    int temp1=weight[j];
                    weight[j]=weight[j+1];
                    weight[j+1]=temp1;
                    int temp2=value[j];
                    value[j]=value[j+1];
                    value[j+1]=temp2;
                }
            }
}
        double totalValue=0;
        for(int i=0;i<n;i++){
            if(capacity>=weight[i]){
                totalValue+=value[i];
                capacity-=weight[i];
            }
            else{
                totalValue+=ratio[i]*capacity;
                break;
            }
                
               

        }
        for(int i=0;i<n;i++){
            System.out.println("Item "+(i+1)+": weight="+weight[i]+", value="+value[i]+", ratio="+String.format("%.2f", ratio[i])+"%");
        }
        System.out.println("Maximum profit: "+totalValue);

    } 
}       
