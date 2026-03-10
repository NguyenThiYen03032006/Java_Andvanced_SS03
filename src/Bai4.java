import java.util.ArrayList;
import java.util.List;

public class Bai4 {
    public static void main(String[] args) {
        record User(String name){};
        List<User> list= new ArrayList<>();
        list.add(new User("a"));
        list.add(new User("b"));
        list.add(new User("a"));
        list.add(new User("c"));
        list.add(new User("b"));

        System.out.println(list.stream().distinct().toList());
    }
}
