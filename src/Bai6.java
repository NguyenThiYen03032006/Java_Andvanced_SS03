import java.util.List;

public class Bai6 {
    public static void main(String[] args) {
        record Post(List<String> tag){};
        List<Post> posts=List.of(
                new Post(List.of("java", "backend")),
                new Post(List.of("python", "data"))
        );
        List<String> all=posts.stream().flatMap(post -> post.tag().stream()).toList();
        System.out.println(all);
    }
}
