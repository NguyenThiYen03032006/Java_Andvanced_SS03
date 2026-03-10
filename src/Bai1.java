import java.util.ArrayList;
import java.util.List;

public class Bai1 {
    record User(String username,String email,String status){};
    public static void main(String[] args) {
        List<User> list = new ArrayList<>();
        list.add(new User("Nguyen Van A", "nva@gmail.com", "active"));
        list.add(new User("Nguyen Van B", "nvb@gmail.com", "inactive"));
        list.add(new User("Nguyen Van C", "nvc@gmail.com", "active"));

        list.forEach(user-> System.out.println(user));
    }
}
