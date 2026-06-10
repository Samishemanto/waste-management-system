import java.io.Serializable;

/**
 * User - Abstract base class for all users in the system
 */
public abstract class User implements Serializable {
    private static int idCounter = 1;
    
    protected int userID;
    protected String name;
    protected String email;
    protected String password;
    protected String phoneNumber;
    
    public User(String name, String email, String password, String phoneNumber) {
        this.userID = idCounter++;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public int getUserID() {
        return userID;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
    
    @Override
    public String toString() {
        return "ID: " + userID + ", Name: " + name + ", Email: " + email;
    }
}