
import java.util.Scanner;


class Main5{
    public static void main(String[] args) {
        System.out.println("Enter Sentence:");
        Scanner sc = new Scanner(System.in);
        String Sentence = sc.nextLine();
        System.out.print("Enter the target letter to find the Second Occurence Index:");
        String[] words = Sentence.split("");
        char target = sc.next().charAt(0);
       
        for(int i = 0;i<words.length;i++){
         if(target==words[i].charAt(0)){
            for(int j = i+1;j<words.length;j++){
                if(target==words[j].charAt(0)){
                    System.out.println("The Second Occurence Index is: " + j);
                    return;
                }
               
            }
            
             }
            else { System.out.println("-1"); break;}
             
         }

        
    
    }
}