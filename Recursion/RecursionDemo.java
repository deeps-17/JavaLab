package Recursion;

public class RecursionDemo {
    static void printData(int num ){
        if ( num ==0 ){
            return ; 
        }
        System.out.println("JAVA");
        printData(num-1);
    }
    public static void main(String[] args) {
        RecursionDemo.printData(6);
    }
    
}
