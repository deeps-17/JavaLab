import java.util.Scanner;
public class power {
    public static int calculatePower( int a , int b){
        return a* calculatePower(a, b-1);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  numbers ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sq = a;
        for( int i =0 ; i<b ; i++){
            sq = sq * a;
            //System.out.println(a);
        }
        System.out.println(sq);
        sc.close();

    }
    
}
