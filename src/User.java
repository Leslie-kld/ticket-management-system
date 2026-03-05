public class User {
    private Long id;
    private String user_name;
    private String role ;

    public User(Long id , String user_name , String role){
        this.id = id ;
        this.user_name = user_name ;
        this.role = role ;

    }

    public void setId(long id) {
        this.id = id;
    }

    public void setUser(String user) {
        this.user_name = user;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getId() {
        return id;
    }

    public String getUser() {
        return user_name;
    }

    public String getRole() {
        return role;
    }
}
