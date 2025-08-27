//count number of words in a sentence 
//import java.util.Scanner;

public class WordCount {
   public static void main(String[] args) {
    
    //Scanner sc = new Scanner(System.in);

    //System.out.println("enter the sentence ");

    String str= " needed sentence   of words ";
    int count = 0 ;
    for ( int i = 0 ; i < str.length()+1 ; i++){
        if ( str.charAt(i) == ' ' && str.charAt(i+1) != ' '){
            count++;
        }
    }
    System.out.println("total words are: "+ count + 1);

   }
}
