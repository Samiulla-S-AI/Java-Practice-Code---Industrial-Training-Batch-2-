import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Sentence:");
        String Sentence = sc.nextLine();
        String words[] = Sentence.split(" ");
        int length = words.length;
        System.out.println("Reversed Sentence is:");
        for(int i = length-1; i >= 0; i--){
            System.out.print(words[i] + " ");
        }

    } }