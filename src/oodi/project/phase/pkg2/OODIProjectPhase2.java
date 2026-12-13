
package oodi.project.phase.pkg2;

public class OODIProjectPhase2 {
    public static void main(String[] args) {
        User user = new Customer("C001", "Nazirul", "0123456789",
                                 "nazirul@mail.com", "pass123");

        if (user.login("nazirul@mail.com", "pass123")) {
            user.showMenu();     
        } else {
            System.out.println("Invalid email or password");
        }
    }
}