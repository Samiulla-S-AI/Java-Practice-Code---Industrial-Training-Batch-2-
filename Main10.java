//convert the sentence to camelCase
import java.util.*;

class Main10{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the Sentence:");
       String Sent = sc.nextLine();
       String words[] = Sent.split(" ");
         StringBuilder camelCase = new StringBuilder();
         camelCase.append(words[0].toLowerCase());
            for(int i=1;i<words.length;i++){
                camelCase.append(words[i].substring(0,1).toUpperCase());
                camelCase.append(words[i].substring(1).toLowerCase());
            }
            System.out.println(camelCase.toString());
    } 
}