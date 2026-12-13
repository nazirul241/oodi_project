
package oodi.project.phase.pkg2;

public class Customer extends User {

    public Customer(String userID, String name, String phoneNumber,
                    String email, String password) {
        super(userID, name, phoneNumber, email, password);
    }

    @Override
    public void showMenu() {
        System.out.println("\n===== CUSTOMER MENU =====");
        System.out.println("1. Place Print Order");
        System.out.println("2. Make Payment");
        System.out.println("3. View Order Status");
        System.out.println("4. Logout");
        System.out.print("Enter choice: ");
    }

}