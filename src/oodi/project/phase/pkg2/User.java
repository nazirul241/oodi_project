
package oodi.project.phase.pkg2;

public abstract class User {

    private String userID;
    private String name;
    private String phoneNumber;
    private String email;
    private String password;

    public User(String userID, String name, String phoneNumber,
                String email, String password) {
        this.userID = userID;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.password = password;
    }

    public String getUserID() { 
        return userID; 
    }
    public String getName() { 
        return name; 
    }
    public String getPhoneNumber() { 
        return phoneNumber; 
    }
    public String getEmail() { 
        return email; 
    }

    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{9,11}")) {
            System.out.println("Phone number must be 9 to 11 digits.");
            return;
        }
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Please enter a valid email.");
            return;
        }
        this.email = email;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 6) {
            System.out.println("Password must be at least 6 characters.");
            return;
        }
        this.password = password;
    }

    
    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void logout() {
        System.out.println("Logged out successfully.");
    }

    public abstract void showMenu();
}
