import java.util.List ;
import java.util.ArrayList ;
import java.time.LocalDateTime ;


public class Ticket {
    private Long id;
    private String title;
    private User created_by;
    private User assigned_to;
    private String description;
    private TicketStatus status;
    private LocalDateTime created_at;
    private List<Comment> comments;

    public Ticket(Long id , String title , User created , String description ){
    this.id = id ;
    this.title = title ;
    this.created_by = created_by ;
    this.description = description ;
    this.status = status ;
    this.created_at = LocalDateTime.now();
    this.comments = new ArrayList<>();
    }

    public Ticket(Long id, String title, String description, User user) {
    }

    public void assigned_to(User user){
        this.assigned_to = user;
        this.status = TicketStatus.IN_PROGRESS ;
    }

    public void changeStatus(TicketStatus staus){
        this.status = status ;
    }

    public void addComment(Comment comment){
        comments.add(comment) ;
    }

    public Long getId(){
        return id ;
    }

    public TicketStatus getStatus(){
        return status ;
    }
@Override
public String toString(){
        return "Ticket Number :"+ id + '\n' + "Title :" + title + '\n' + "Decription :" + description + '\n' + "Status :"+ status + '\n' + "Created by :" + "Assigned to :" + (assigned_to != null ? assigned_to : "Not assigned to anyone") + '\n'+ "Comments :" + comments.size() + '\n' + "-----------------------";

}
    public void printComments() {
        for (Comment comment : comments) {
            System.out.println(comment);
        }
    }
}


