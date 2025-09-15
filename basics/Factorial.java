import java.util.Scanner;
public class Factorial {
    public static int fact(int n ){
        if(n==0 || n==1){
            return 1 ; 
        } 
        else 
        return fact(n-1);

    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter n ");
    int num = sc.nextInt();
    int fact = 1; 
    for( int i = 1 ; i<= num ; i++){
        fact = fact * i;

    }
    System.out.println(fact);
    sc.close();
    }
    
}
