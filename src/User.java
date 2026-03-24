public abstract class User {
    private String ci;
    private String name;
    private String email;
    private String password;
    protected String userID;

    public User(String ci, String name, String email, String password) {
        this.ci = ci;
        this.name = name;
        this.email = email;
        this.password = password;
        this.userID = generateUserID();
    }

    public abstract String generateUserID();

    public String getName() { return name; }
    public String getUserID() { return userID; }
    public String getCi() { return ci; }
}