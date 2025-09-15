import java.util.Scanner ;

public class Rotate { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number n : ");
        int n = sc.nextInt();

        System.out.println("enter number of rotations r :");
        int r = sc.nextInt();
        int num = n;
        int digits=0;
        while(num!=0){
            num = num /10;
            digits++ ; 
        }
        r = r%digits;
        if(r != 0){
            int powR = (int) Math.pow(10, r);             // 10^r
            int powDR = (int) Math.pow(10, digits - r);  // 10^(d-r)

            int lastPart = n % powR;     // last r digits
            int firstPart = n / powR;    // first (d-r) digits

            int rotatedNumber = lastPart * powDR + firstPart; 
            System.out.println("The rotated number is: " + rotatedNumber);
        } else {
            System.out.println("The rotated number is: " + n);
        }

        sc.close();
    }
}