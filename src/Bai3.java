import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Bai3 {
    record User(String username){};
    static List<User> list=new ArrayList<>();
    public static void main(String[] args) {

        list.add(new User("alice"));
        list.add(new User("bob"));
        list.add(new User("charlie"));

        Optional<User> user=findUserByUsername("alice");
        user.ifPresentOrElse(u-> System.out.println("Welcome alice"),
                ()-> System.out.println("Guest login"));

    }
    public static Optional<User> findUserByUsername(String name){
        return list.stream().filter(u->u.username.equals(name)).findFirst();
    }
}
