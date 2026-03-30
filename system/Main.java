package system;

import java.util.Scanner;
import user.Account;

public class Main {
    private static final double TICKET_PRICE = 5.0;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private static int readMenuChoice(Scanner input) {
        while (true) {
            String choiceInput = input.nextLine().trim();
            try {
                return Integer.parseInt(choiceInput);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a number.");
                System.out.print("Enter your choice: ");
            }
        }
    }

    private static void validateEmailOrThrow(String email) {
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("Invalid email format. Please enter a valid email.");
        }
    }

    private static void validatePasswordOrThrow(String password){
        if (password == null){
            throw new IllegalArgumentException("Invalid password. Please enter a valid password.");
        }
    }

    public static void main(String[] args) {
        boolean running = true;
        Scanner input = new Scanner(System.in);
        Cinema cinema = new Cinema("Cineplex", "Phnom Penh");
        cinema.seed_Data();

        while (running) {
            System.out.println("--- CINEMA MANAGEMENT SYSTEM ---");
            System.out.println("Please login to proceed ->");

            String email;
            while (true) {
                System.out.print("Enter email: ");
                email = input.nextLine().trim();
                try {
                    validateEmailOrThrow(email);
                    break;
                } catch (IllegalArgumentException exception) {
                    System.out.println(exception.getMessage());
                }
            }

            Account targetAccount = cinema.find_Account(email);
            if (targetAccount == null) {
                System.out.println("Account not found! Please check your credentials.");
                continue;
            }

            String password;
            while (true) {
                System.out.print("Enter password: ");
                password = input.nextLine().trim();
                try {
                    validatePasswordOrThrow(password);
                    break;
                } catch (IllegalArgumentException exception) {
                    System.out.println(exception.getMessage());
                }
            }

            if (!targetAccount.login(email, password)) {
                System.out.println("Invalid email or password! Please check your credentials.");
                continue;
            }

            cinema.login_Account(targetAccount);
            System.out.println("Login successful!");
            if (cinema.getCurrentUser() == null) {
                continue;
            }

            boolean inMainMenu = true;

            while (inMainMenu) {
                System.out.println("Currently logged in: " + cinema.getCurrentUser().getAccountType().toUpperCase());
                System.out.println("--- Cinema management system ---");
                int i = 1;

                for (String action : cinema.getActions()) {
                    System.out.println(i + ". " + action);
                    i++;
                }

                System.out.println("Enter your choice: ");
                int choice = readMenuChoice(input);
                switch (choice) {
                    case 1:
                        cinema.logout_Account();
                        System.out.println("Logged out successfully!");
                        inMainMenu = false;
                        break;
                    case 2:
                        if (cinema.getCurrentUser().can(Cinema.CREATE_CUSTOMER)) {
                            System.out.println("Enter customer's email: ");
                            email = input.nextLine().trim();
                            while (true) {
                                System.out.print("Enter email: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            System.out.println("Enter customer's name: ");
                            String name = input.nextLine().trim();
                            System.out.println("Enter customer's phone number: ");
                            String phoneNumber = input.nextLine().trim();

                            cinema.create_Customer(name, email, phoneNumber);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 3:
                        if (cinema.getCurrentUser().can(Cinema.CREATE_STAFF_ACCOUNT)) {
                            System.out.println("Enter staff member's email: ");
                            email = input.nextLine().trim();
                            System.out.println("Enter staff member's password: ");
                            password = input.nextLine().trim();
                            System.out.println("Enter staff member's name: ");
                            String name = input.nextLine().trim();
                            System.out.println("Enter staff member's phone number: ");
                            String phoneNumber = input.nextLine().trim();
                            System.out.println("Enter staff member's position: ");
                            String position = input.nextLine().trim();
                            System.out.println("Enter staff member's salary: ");
                            float salary = input.nextFloat();
                            input.nextLine();

                            cinema.create_Staff_Account(name, email, password, phoneNumber, position, salary);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 4:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_STAFF_ACCOUNT)) {
                            System.out.println("Enter the email of the staff account you want to update: ");
                            email = input.nextLine().trim();
                            System.out.println("Enter the new name (Leave empty to keep current): ");
                            String name = input.nextLine().trim();
                            System.out.println("Enter the new password (Leave empty to keep current): ");
                            password = input.nextLine().trim();
                            System.out.println("Enter the new phone number (Leave empty to keep current): ");
                            String phoneNumber = input.nextLine().trim();

                            cinema.update_Staff_Account(name, email, password, phoneNumber);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 5:
                        if (cinema.getCurrentUser().can(Cinema.DELETE_STAFF_ACCOUNT)) {
                            System.out.println("Enter the email of the staff account you want to delete: ");
                            email = input.nextLine().trim();
                            cinema.delete_Staff_Account(email);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 6:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_MOVIES)) {
                            cinema.view_Movies();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 7:
                        if (cinema.getCurrentUser().can(Cinema.ADD_MOVIE)) {
                            System.out.println("Enter movie title: ");
                            String title = input.nextLine().trim();
                            System.out.println("Enter movie genre: ");
                            String genre = input.nextLine().trim();
                            System.out.println("Enter movie duration (in minutes): ");
                            int duration = input.nextInt();
                            System.out.println("Enter movie rating (out of 10): ");
                            double rating = input.nextDouble();
                            input.nextLine();
                            System.out.println("Enter movie director: ");
                            String director = input.nextLine().trim();

                            cinema.add_Movie(title, genre, duration, rating, director);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 8:
                        if (cinema.getCurrentUser().can(Cinema.REMOVE_MOVIE)) {
                            System.out.println("Enter the ID of the movie you want to remove: ");
                            int id = input.nextInt();
                            input.nextLine();
                            cinema.remove_Movie(id);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 9:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_MOVIE)) {
                            System.out.println("Enter the ID of the movie you want to update: ");
                            int id = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter new movie title (Leave empty to keep current): ");
                            String title = input.nextLine().trim();
                            System.out.println("Enter new movie genre (Leave empty to keep current): ");
                            String genre = input.nextLine().trim();
                            System.out.println("Enter new movie duration (in minutes, Leave empty to keep current): ");
                            String durationInput = input.nextLine().trim();
                            System.out.println("Enter new movie rating (out of 10, Leave empty to keep current): ");
                            String ratingInput = input.nextLine().trim();
                            System.out.println("Enter new movie director (Leave empty to keep current): ");
                            String director = input.nextLine().trim();
                            int duration = durationInput.isEmpty() ? -1 : Integer.parseInt(durationInput);
                            double rating = ratingInput.isEmpty() ? -1 : Double.parseDouble(ratingInput);
                            cinema.update_Movie(id, title, genre, duration, rating, director);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 10:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_SHOWTIMES)) {
                            cinema.view_Showtimes();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 11:
                        if (cinema.getCurrentUser().can(Cinema.ADD_SHOWTIME)) {
                            System.out.println("Enter movie ID for the showtime: ");
                            int movieID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter hall ID for the showtime: ");
                            int hallID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter showtime date (YYYY-MM-DD): ");
                            String date = input.nextLine().trim();
                            System.out.println("Enter showtime start time (HH:MM): ");
                            String startTime = input.nextLine().trim();
                            System.out.println("Enter showtime end time (HH:MM): ");
                            String endTime = input.nextLine().trim();
                            cinema.add_Showtime(date, movieID, hallID, startTime, endTime);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 12:
                        if (cinema.getCurrentUser().can(Cinema.REMOVE_SHOWTIME)) {
                            System.out.println("Enter the ID of the showtime you want to remove: ");
                            int showtimeID = input.nextInt();
                            input.nextLine();
                            cinema.remove_Showtime(showtimeID);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 13:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_SHOWTIME)) {
                            System.out.println("Enter the ID of the showtime you want to update: ");
                            int showtimeID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter new movie ID for the showtime (Leave empty to keep current): ");
                            int movieID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter new hall ID for the showtime (Leave empty to keep current): ");
                            int hallID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter new showtime date (YYYY-MM-DD, Leave empty to keep current): ");
                            String date = input.nextLine().trim();
                            System.out.println("Enter new showtime start time (HH:MM, Leave empty to keep current): ");
                            String startTime = input.nextLine().trim();
                            System.out.println("Enter new showtime end time (HH:MM, Leave empty to keep current): ");
                            String endTime = input.nextLine().trim();

                            cinema.update_Showtime(showtimeID, date, movieID, hallID, startTime, endTime);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 14:
                        if (cinema.getCurrentUser().can(Cinema.BOOK_TICKET)) {
                            System.out.println("Enter email of the customer booking the ticket: ");
                            email = input.nextLine().trim();
                            System.out.println("Enter showtime ID to book ticket for: ");
                            int showtimeID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter number of tickets to book: ");
                            int numberOfTickets = input.nextInt();
                            input.nextLine();
                            cinema.create_Order(email, numberOfTickets, TICKET_PRICE);
                            if (cinema.findOrderByCustomerEmail(email) != null) {
                                cinema.book_Ticket(cinema.findOrderByCustomerEmail(email).getOrderID(), showtimeID, TICKET_PRICE);
                            }
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 15:
                        if (cinema.getCurrentUser().can(Cinema.CANCEL_BOOKING)) {
                            System.out.println("Enter order ID: ");
                            int orderID = input.nextInt();
                            input.nextLine();
                            System.out.println("Enter ticket ID: ");
                            int ticketID = input.nextInt();
                            input.nextLine();
                            cinema.cancel_Booking(orderID, ticketID);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 16:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_ORDERS)) {
                            cinema.view_Orders();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    case 17:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_CUSTOMERS)) {
                            cinema.view_Customers();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
}
