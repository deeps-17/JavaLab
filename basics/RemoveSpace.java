public class RemoveSpace {
    public static void main(String[] args) {
        StringBuilder str = new StringBuilder();
        str.append("this is the sentence ");
        for ( int i = 0 ; i<str.length(); i++){
            
            if(str.charAt(i)==' '){
                str = str.deleteCharAt(i);

            }
           
        }
        System.out.println(str);
    }

    
}
