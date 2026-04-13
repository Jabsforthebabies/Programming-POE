/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package accountsystem;

/**
 *
 * @author User
 */
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.HashMap;
import java.util.Map;
    /**
     * @param args the command line arguments
     */
   public class AccountSystem {
    private static Map<String, User> registeredUsers = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== USER AUTHENTICATION SYSTEM ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    loginUser();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    public static class Login {
        private User currentUser;
        
        // Boolean methods
        public boolean checkUsername(String username) {
            return username != null && 
                   username.length() <= 5 && 
                   username.contains("_");
        }
        
        public boolean checkPasswordComplexity(String password) {
            if (password == null || password.length() < 8) {
                return false;
            }
            
            boolean hasUpperCase = Pattern.compile("[A-Z]").matcher(password).find();
            boolean hasDigit = Pattern.compile("[0-9]").matcher(password).find();
            boolean hasSpecialChar = Pattern.compile("[^A-Za-z0-9]").matcher(password).find();
            
            return hasUpperCase && hasDigit && hasSpecialChar;
        }
        
        public boolean checkCellPhoneNumber(String phoneNumber) {
            // South African phone numbers must start with +27 followed by 9 digits
            return phoneNumber != null && 
                   Pattern.compile("^\\+27[0-9]{9}$").matcher(phoneNumber).matches();
        }
        
        public boolean loginUser(String username, String password) {
            User user = registeredUsers.get(username);
            if (user != null && user.password.equals(password)) {
                this.currentUser = user;
                return true;
            }
            return false;
        }
        
        // String methods
        public String registerUser(String username, String password, String phoneNumber, 
                                 String firstName, String lastName) {
            if (!checkUsername(username)) {
                return "Username is not correctly formatted; please ensure that your username contains an underscore and is no longer than 5 characters in length";
            }
            
            if (!checkPasswordComplexity(password)) {
                return "Password must be at least 8 characters long and contain a capital letter, a number, and a special character";
            }
            
            if (!checkCellPhoneNumber(phoneNumber)) {
                return "Phone number must be a valid South African number with international code (+27 followed by 9 digits)";
            }
            
            if (registeredUsers.containsKey(username)) {
                return "Username already exists. Please choose a different username.";
            }
            
            User newUser = new User(username, password, phoneNumber, firstName, lastName);
            registeredUsers.put(username, newUser);
            return "Username successfully captured";
        }
        
        public String returnLoginStatus(String username, String password) {
            if (loginUser(username, password)) {
                return "Welcome " + currentUser.firstName + ", " + currentUser.lastName + ". It's great to see you again.";
            }
            return "Invalid username or password. Please try again.";
        }
    }
    
    public static class User {
        String username;
        String password;
        String phoneNumber;
        String firstName;
        String lastName;
        
        public User(String username, String password, String phoneNumber, 
                   String firstName, String lastName) {
            this.username = username;
            this.password = password;
            this.phoneNumber = phoneNumber;
            this.firstName = firstName;
            this.lastName = lastName;
        }
    }
    
    private static void registerUser() {
        Login loginSystem = new Login();
        
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter username (max 5 chars with underscore): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password (8+ chars, uppercase, number, special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter South African cell phone number (+27xxxxxxxxx): ");
        String phoneNumber = scanner.nextLine();
        
        String result = loginSystem.registerUser(username, password, phoneNumber, firstName, lastName);
        System.out.println(result);
    }
    
    private static void loginUser() {
        Login loginSystem = new Login();
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        String status = loginSystem.returnLoginStatus(username, password);
        System.out.println(status);
    }
}

