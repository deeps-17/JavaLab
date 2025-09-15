public class StringSpeed {
    public static void main(String[] args) {
        System.out.println("start time : " + System.nanoTime());
        StringBuffer name = new StringBuffer();
        for( int i =0 ; i< 100000 ; i++){
            name.append("a");
        }
        System.out.println("end time : "+ System.nanoTime());

    }
    
}
