import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Bai5 {
    public static void main(String[] args) {
        record User(String name){};
        List<User> list= new ArrayList<>();
        list.add(new User("alexander"));
        list.add(new User("alice"));
        list.add(new User("charlotte"));
        list.add(new User("Benjamin"));
        list.add(new User("bob"));
        list.add(new User("john"));

        List<User> listName=list.stream().sorted(
                Comparator.comparingInt((User u)->u.name().length())
                        .reversed()).limit(3).toList();
        System.out.println(listName);
    }
}
