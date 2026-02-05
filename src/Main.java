import core.*;
import repository.InMemoryUserRepository;
import service.UserService;
import service.UserServiceImpl;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserServiceImpl(new InMemoryUserRepository());

        boolean running = true;

        while (running) {
            System.out.println("\n1. Add User");
            System.out.println("2. List Users");
            System.out.println("3. Get User by ID");
            System.out.println("4. Delete User");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Role (1=Admin, 2=Regular): ");
                    int roleChoice = scanner.nextInt();
                    scanner.nextLine();

                    Role role;
                    if (roleChoice == 1) {
                        System.out.print("Enter Department: ");
                        String dept = scanner.nextLine();
                        role = new AdminRole(dept);
                    } else {
                        System.out.print("Enter Team: ");
                        String team = scanner.nextLine();
                        role = new RegulerRole(team);
                    }

                    try {
                        userService.addUser(new UserRecord(id, name, email, role)).get();
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getCause().getMessage());
                    }
                }
                case 2 -> {
                    List<UserRecord> users = userService.listUsers().get();
                    System.out.println("\nAll Users:");
                    for (UserRecord u : users) {
                        System.out.print("ID: " + u.id() + ", Name: " + u.name() + ", Email: " + u.email());
                        if (u.role() instanceof AdminRole a) {
                            System.out.println(", Role: Admin, Dept: " + a.getDepartment());
                        } else if (u.role() instanceof RegulerRole r) {
                            System.out.println(", Role: Regular, Team: " + r.getTeams());
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    try {
                        UserRecord u = userService.getUser(id).get();
                        System.out.print("ID: " + u.id() + ", Name: " + u.name() + ", Email: " + u.email());
                        if (u.role() instanceof AdminRole a) {
                            System.out.println(", Role: Admin, Dept: " + a.getDepartment());
                        } else if (u.role() instanceof RegulerRole r) {
                            System.out.println(", Role: Regular, Team: " + r.getTeams());
                        }
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getCause().getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    userService.deleteUser(id).get();
                }
                case 5 -> {
                    running = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }
}
