import java.util.ArrayList;
import java.util.List;

public class Bai2 {
    public static void main(String[] args) {
        List<String> listEmail=new ArrayList<>();
        listEmail.add("alice@gmail.com");
        listEmail.add("bob@yahoo.com");
        listEmail.add("charlie@gmail.com");

        // loc
       List<String> list= listEmail.stream().filter(v->v.contains("@gmail.com")).toList();
       list.forEach(l->{
           int index=l.indexOf("@");
           System.out.println(l.substring(0,index));// loai bo sau @
       });
    }
}
