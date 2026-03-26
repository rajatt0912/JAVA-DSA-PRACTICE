import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class metro{
    
    // User class to represent a user profile
    static class User {
        private String name;
        private int age;
        private String gender;
        private String religion;
        private String education;
        private String occupation;
        private String city;
        private String maritalStatus;

        // Constructor
        public User(String name, int age, String gender, String religion, String education,
                    String occupation, String city, String maritalStatus) {
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.religion = religion;
            this.education = education;
            this.occupation = occupation;
            this.city = city;
            this.maritalStatus = maritalStatus;
        }

        // Getters and setters
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getGender() {
            return gender;
        }

        public String getReligion() {
            return religion;
        }

        public String getEducation() {
            return education;
        }

        public String getOccupation() {
            return occupation;
        }

        public String getCity() {
            return city;
        }

        public String getMaritalStatus() {
            return maritalStatus;
        }

        // ToString method for easy display of the user's profile
        @Override
        public String toString() {
            return "Name: " + name + "\nAge: " + age + "\nGender: " + gender + "\nReligion: " + religion + "\nEducation: " + education +
                   "\nOccupation: " + occupation + "\nCity: " + city + "\nMarital Status: " + maritalStatus;
        }
    }

    // UserManager class to manage users and their profiles
    static class UserManager {
        private List<User> userList;

        // Constructor
        public UserManager() {
            userList = new ArrayList<>();
        }

        // Method to register a new user
        public void registerUser(User user) {
            userList.add(user);
        }

        // Method to search users based on criteria
        public List<User> searchUsers(String gender, String religion, String education, String occupation, String city) {
            List<User> matchedUsers = new ArrayList<>();
            for (User user : userList) {
                if ((gender == null || user.getGender().equalsIgnoreCase(gender)) &&
                    (religion == null || user.getReligion().equalsIgnoreCase(religion)) &&
                    (education == null || user.getEducation().equalsIgnoreCase(education)) &&
                    (occupation == null || user.getOccupation().equalsIgnoreCase(occupation)) &&
                    (city == null || user.getCity().equalsIgnoreCase(city))) {
                    matchedUsers.add(user);
                }
            }
            return matchedUsers;
        }
    }

    // Main class to run the program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserManager userManager = new UserManager();

        while (true) {
            System.out.println("\n--- Matrimonial Site ---");
            System.out.println("1. Register User");
            System.out.println("2. Search Users");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (choice == 1) {
                // Register User
                System.out.println("\nEnter user details:");
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Age: ");
                int age = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                System.out.print("Gender (Male/Female): ");
                String gender = scanner.nextLine();
                System.out.print("Religion: ");
                String religion = scanner.nextLine();
                System.out.print("Education: ");
                String education = scanner.nextLine();
                System.out.print("Occupation: ");
                String occupation = scanner.nextLine();
                System.out.print("City: ");
                String city = scanner.nextLine();
                System.out.print("Marital Status (Single/Married/Divorced): ");
                String maritalStatus = scanner.nextLine();

                // Create user and register
                User newUser = new User(name, age, gender, religion, education, occupation, city, maritalStatus);
                userManager.registerUser(newUser);
                System.out.println("\nUser registered successfully!");

            } else if (choice == 2) {
                // Search Users
                System.out.println("\nEnter search criteria (leave empty to skip):");
                System.out.print("Gender (Male/Female): ");
                String gender = scanner.nextLine();
                System.out.print("Religion: ");
                String religion = scanner.nextLine();
                System.out.print("Education: ");
                String education = scanner.nextLine();
                System.out.print("Occupation: ");
                String occupation = scanner.nextLine();
                System.out.print("City: ");
                String city = scanner.nextLine();

                // Search and display results
                List<User> searchResults = userManager.searchUsers(
                        gender.isEmpty() ? null : gender,
                        religion.isEmpty() ? null : religion,
                        education.isEmpty() ? null : education,
                        occupation.isEmpty() ? null : occupation,
                        city.isEmpty() ? null : city
                );

                if (searchResults.isEmpty()) {
                    System.out.println("\nNo users found with the given criteria.");
                } else {
                    System.out.println("\nSearch Results:");
                    for (User user : searchResults) {
                        System.out.println(user);
                        System.out.println("----------------------");
                    }
                }

            } else if (choice == 3) {
                System.out.println("Exiting the program...");
                break;
            } else {
                System.out.println("Invalid choice, please try again.");
            }
        }
        scanner.close();
    }
}


