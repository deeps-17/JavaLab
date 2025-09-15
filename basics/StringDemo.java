public class StringDemo {
    public static void main(String[] args) {
        // String name = "Deepak";
        // System.out.println("address before change : "+name.hashCode());
        // name = name + " Sharma ";
        //System.out.println("address after changes: "+name.hashCode());
       
       { // stringBuilder and string buffer are mutable 

        StringBuilder sb = new StringBuilder();
        System.out.println(sb.capacity());
        sb.append("abdkdashfsiooigkdjndijlsaijfkasnfskdndls");
        System.out.println(sb.capacity());
        StringBuffer sb2 = new StringBuffer();
        System.out.println(sb2.capacity());
        sb2.append("abdkdashfsiooigkdjndijlsaijfkasnfskdndls");
        System.out.println(sb2.capacity());
       }
    
    }
    
}
