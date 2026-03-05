import java.time.LocalDateTime;

public class Comment {
    private String message ;
    private User created_by ;
    private LocalDateTime created_at ;

    public Comment(String message , User created_by) {
        this.message = message ;
        this.created_by = created_by ;
        this.created_at = LocalDateTime.now();


    }
    @Override
    public String toString(){
        return created_by.getUser() + "_ "+ created_at+ "- " + message;
    }
}
