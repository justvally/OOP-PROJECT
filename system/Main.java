package system;

import java.io.Console;
import java.util.Scanner;
import other.Order;
import other.Showtime;
import user.Account;

public class Main {
    private static final double TICKET_PRICE = 5.0;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static boolean passwordMaskingUnavailableShown = false;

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

    private static String readPasswordInput(Scanner input, String prompt) {
        Console console = System.console();
        if (console != null) {
            char[] chars = console.readPassword(prompt);
            if (chars == null) {
                return "";
            }
            return new String(chars).trim();
        }

        if (!passwordMaskingUnavailableShown) {
            System.out.println("Password masking is unavailable in this console. Input will be visible.");
            passwordMaskingUnavailableShown = true;
        }
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int readPositiveIntegerOrThrow(Scanner input, String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String userInput = input.nextLine().trim();
            
            // Check if input is empty
            if (userInput.isEmpty()) {
                System.out.println(fieldName + " cannot be empty. Please enter a valid number.");
                continue;
            }
            
            // Reject non-numeric input such as "u7", "abc", "12.5", "@3"
            if (!userInput.matches("\\d+")) {
                System.out.println("Invalid input. " + fieldName + " must contain only numbers, not letters or special characters.");
                continue;
            }
            
            try {
                int value = Integer.parseInt(userInput);
                
                // Validate positive
                if (value <= 0) {
                    System.out.println(fieldName + " must be a positive number (greater than 0).");
                    continue;
                }
                
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. " + fieldName + " must be a valid integer.");
            }
        }
    }

    private static void validateEmailOrThrow(String email) {
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("Invalid email format. Please enter a valid email.");
        }
    }

    private static void validatePasswordOrThrow(String password){
        if (password == null || password.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid password. Please enter a valid password.");
        }
    }

    private static void validateRequiredTextOrThrow(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }

    private static void validateNameOrThrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        
        String trimmedName = name.trim();
        
        // Check length (between 2 and 50 characters)
        if (trimmedName.length() < 2 || trimmedName.length() > 50) {
            throw new IllegalArgumentException("Name must be between 2 and 50 characters.");
        }
        
        // Check if name contains only letters, spaces, and hyphens
        if (!trimmedName.matches("[a-zA-Z\\s\\-']+")) {
            throw new IllegalArgumentException("Name can only contain letters, spaces, hyphens, and apostrophes.");
        }
    }

    private static void validateNormalStringOrThrow(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        
        String trimmedInput = input.trim();
        
        // Check length (between 2 and 40 characters)
        if (trimmedInput.length() < 2 || trimmedInput.length() > 40) {
            throw new IllegalArgumentException(fieldName + " must be between 2 and 40 characters.");
        }
        
        // Check if input contains only letters, spaces, and hyphens
        if (!trimmedInput.matches("[a-zA-Z\\s\\-']+")) {
            throw new IllegalArgumentException(fieldName + " can only contain letters, spaces, hyphens, and apostrophes.");
        }
    }

    private static void validatePhoneNumberOrThrow(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        
        String trimmedPhone = phoneNumber.trim();
        
        // Check length (between 9 and 10 digits without country code)
        if (trimmedPhone.length() < 9 || trimmedPhone.length() > 10) {
            throw new IllegalArgumentException("Phone number must be 9 or 10 digits.");
        }
        
        // Check if phone number contains only digits
        if (!trimmedPhone.matches("\\d+")) {
            throw new IllegalArgumentException("Phone number can only contain digits.");
        }
    }

    private static void validatePositiveIntegerOrThrow(int value, String fieldName) {
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be a positive number.");
        }
    }

    private static void validateOptionalNameOrThrow(String name) {
        if (name != null && !name.trim().isEmpty()) {
            validateNameOrThrow(name);
        }
    }

    private static void validateOptionalPhoneNumberOrThrow(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            validatePhoneNumberOrThrow(phoneNumber);
        }
    }

    private static void validateOptionalNormalStringOrThrow(String input, String fieldName) {
        if (input != null && !input.trim().isEmpty()) {
            validateNormalStringOrThrow(input, fieldName);
        }
    }

    private static int parseOptionalPositiveIntegerOrDefault(String input, String fieldName, int defaultValue) {
        if (input == null || input.trim().isEmpty()) {
            return defaultValue;
        }

        String trimmedInput = input.trim();
        if (!trimmedInput.matches("\\d+")) {
            throw new IllegalArgumentException(fieldName + " must contain only numbers when provided.");
        }

        try {
            int value = Integer.parseInt(trimmedInput);
            validatePositiveIntegerOrThrow(value, fieldName);
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " is out of range.");
        }
    }

    private static double parseOptionalRatingOrDefault(String input, String fieldName, double defaultValue) {
        if (input == null || input.trim().isEmpty()) {
            return defaultValue;
        }

        try {
            double value = Double.parseDouble(input.trim());
            if (value < 0 || value > 10) {
                throw new IllegalArgumentException(fieldName + " must be between 0 and 10.");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }
    }

    private static float readNonNegativeFloatOrThrow(Scanner input, String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String valueInput = input.nextLine().trim();

            if (valueInput.isEmpty()) {
                System.out.println(fieldName + " cannot be empty.");
                continue;
            }

            try {
                float value = Float.parseFloat(valueInput);
                if (value < 0) {
                    System.out.println(fieldName + " cannot be negative.");
                    continue;
                }
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. " + fieldName + " must be a valid number.");
            }
        }
    }

    private static double readRatingOrThrow(Scanner input, String prompt, String fieldName) {
        while (true) {
            System.out.print(prompt);
            String valueInput = input.nextLine().trim();

            if (valueInput.isEmpty()) {
                System.out.println(fieldName + " cannot be empty.");
                continue;
            }

            try {
                double value = Double.parseDouble(valueInput);
                if (value < 0 || value > 10) {
                    System.out.println(fieldName + " must be between 0 and 10.");
                    continue;
                }
                return value;
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. " + fieldName + " must be a valid number.");
            }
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
                password = readPasswordInput(input, "Enter password: ");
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
                    // Case 1: Log out the current account and return to login screen.
                    case 1:
                        cinema.logout_Account();
                        System.out.println("Logged out successfully!");
                        inMainMenu = false;
                        break;
                    // Case 2: Create a new customer with profile, password, and initial balance.
                    case 2:
                        if (cinema.getCurrentUser().can(Cinema.CREATE_CUSTOMER)) {
                            while (true) {
                                System.out.print("Enter customer's email: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String name;
                            while (true) {
                                System.out.print("Enter customer's name: ");
                                name = input.nextLine().trim();
                                try {
                                    validateNameOrThrow(name);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String phoneNumber;
                            while (true) {
                                System.out.print("Enter customer's phone number: ");
                                phoneNumber = input.nextLine().trim();
                                try {
                                    validatePhoneNumberOrThrow(phoneNumber);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String customerPassword;
                            while (true) {
                                customerPassword = readPasswordInput(input, "Enter customer's password: ");
                                try {
                                    validatePasswordOrThrow(customerPassword);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            double initialBalance = readNonNegativeFloatOrThrow(input, "Enter customer's initial balance: ", "Initial balance");

                            cinema.create_Customer(name, email, customerPassword, phoneNumber, initialBalance);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 3: Create a new staff account (Cashier/Admin/Manager).
                    case 3:
                        if (cinema.getCurrentUser().can(Cinema.CREATE_STAFF_ACCOUNT)) {
                            while (true) {
                                System.out.print("Enter staff member's email: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            while (true) {
                                password = readPasswordInput(input, "Enter staff member's password: ");
                                try {
                                    validatePasswordOrThrow(password);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String name;
                            while (true) {
                                System.out.print("Enter staff member's name: ");
                                name = input.nextLine().trim();
                                try {
                                    validateNameOrThrow(name);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String phoneNumber;
                            while (true) {
                                System.out.print("Enter staff member's phone number: ");
                                phoneNumber = input.nextLine().trim();
                                try {
                                    validatePhoneNumberOrThrow(phoneNumber);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String position;
                            while (true) {
                                System.out.print("Enter staff member's position: ");
                                position = input.nextLine().trim();
                                try {
                                    validateNormalStringOrThrow(position, "Position");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            float salary = readNonNegativeFloatOrThrow(input, "Enter staff member's salary: ", "Salary");

                            cinema.create_Staff_Account(name, email, password, phoneNumber, position, salary);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 4: Update an existing staff account after current password verification.
                    case 4:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_STAFF_ACCOUNT)) {
                            while (true) {
                                System.out.print("Enter the email of the staff account you want to update: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String currentPassword;
                            while (true) {
                                currentPassword = readPasswordInput(input, "Enter the current password of this account: ");
                                try {
                                    validatePasswordOrThrow(currentPassword);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String name;
                            while (true) {
                                System.out.print("Enter the new name (Leave empty to keep current): ");
                                name = input.nextLine().trim();
                                try {
                                    validateOptionalNameOrThrow(name);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            while (true) {
                                password = readPasswordInput(input, "Enter the new password (Leave empty to keep current): ");
                                try {
                                    if (!password.isEmpty()) {
                                        validatePasswordOrThrow(password);
                                    }
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String phoneNumber;
                            while (true) {
                                System.out.print("Enter the new phone number (Leave empty to keep current): ");
                                phoneNumber = input.nextLine().trim();
                                try {
                                    validateOptionalPhoneNumberOrThrow(phoneNumber);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            cinema.update_Staff_Account(name, email, currentPassword, password, phoneNumber);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 5: Delete a staff account by email.
                    case 5:
                        if (cinema.getCurrentUser().can(Cinema.DELETE_STAFF_ACCOUNT)) {
                            while (true) {
                                System.out.print("Enter the email of the staff account you want to delete: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            cinema.delete_Staff_Account(email);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 6: Display all movies.
                    case 6:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_MOVIES)) {
                            cinema.view_Movies();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 7: Add a new movie.
                    case 7:
                        if (cinema.getCurrentUser().can(Cinema.ADD_MOVIE)) {
                            String title;
                            while (true) {
                                System.out.print("Enter movie title: ");
                                title = input.nextLine().trim();
                                try {
                                    validateRequiredTextOrThrow(title, "Title");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String genre;
                            while (true) {
                                System.out.print("Enter movie genre: ");
                                genre = input.nextLine().trim();
                                try {
                                    validateNormalStringOrThrow(genre, "Genre");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            int duration = readPositiveIntegerOrThrow(input, "Enter movie duration (in minutes): ", "Duration");
                            double rating = readRatingOrThrow(input, "Enter movie rating (out of 10): ", "Rating");
                            String director;
                            while (true) {
                                System.out.print("Enter movie director: ");
                                director = input.nextLine().trim();
                                try {
                                    validateNormalStringOrThrow(director, "Director");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            cinema.add_Movie(title, genre, duration, rating, director);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 8: Remove a movie by its ID.
                    case 8:
                        if (cinema.getCurrentUser().can(Cinema.REMOVE_MOVIE)) {
                            int id = readPositiveIntegerOrThrow(input, "Enter the ID of the movie you want to remove: ", "Movie ID");
                            cinema.remove_Movie(id);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 9: Update movie details by ID.
                    case 9:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_MOVIE)) {
                            int id = readPositiveIntegerOrThrow(input, "Enter the ID of the movie you want to update: ", "Movie ID");
                            System.out.print("Enter new movie title (Leave empty to keep current): ");
                            String title = input.nextLine().trim();
                            String genre;
                            while (true) {
                                System.out.print("Enter new movie genre (Leave empty to keep current): ");
                                genre = input.nextLine().trim();
                                try {
                                    validateOptionalNormalStringOrThrow(genre, "Genre");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            int duration;
                            while (true) {
                                System.out.print("Enter new movie duration (in minutes, Leave empty to keep current): ");
                                String durationInput = input.nextLine().trim();
                                try {
                                    duration = parseOptionalPositiveIntegerOrDefault(durationInput, "Duration", -1);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            double rating;
                            while (true) {
                                System.out.print("Enter new movie rating (out of 10, Leave empty to keep current): ");
                                String ratingInput = input.nextLine().trim();
                                try {
                                    rating = parseOptionalRatingOrDefault(ratingInput, "Rating", -1);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String director;
                            while (true) {
                                System.out.print("Enter new movie director (Leave empty to keep current): ");
                                director = input.nextLine().trim();
                                try {
                                    validateOptionalNormalStringOrThrow(director, "Director");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            cinema.update_Movie(id, title, genre, duration, rating, director);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 10: Display all showtimes.
                    case 10:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_SHOWTIMES)) {
                            cinema.view_Showtimes();
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 11: Add a new showtime for a movie and hall.
                    case 11:
                        if (cinema.getCurrentUser().can(Cinema.ADD_SHOWTIME)) {
                            int movieID = readPositiveIntegerOrThrow(input, "Enter movie ID for the showtime: ", "Movie ID");
                            int hallID = readPositiveIntegerOrThrow(input, "Enter hall ID for the showtime: ", "Hall ID");
                            String date;
                            while (true) {
                                System.out.print("Enter showtime date (YYYY-MM-DD): ");
                                date = input.nextLine().trim();
                                try {
                                    validateRequiredTextOrThrow(date, "Date");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String startTime;
                            while (true) {
                                System.out.print("Enter showtime start time (HH:MM): ");
                                startTime = input.nextLine().trim();
                                try {
                                    validateRequiredTextOrThrow(startTime, "Start time");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String endTime;
                            while (true) {
                                System.out.print("Enter showtime end time (HH:MM): ");
                                endTime = input.nextLine().trim();
                                try {
                                    validateRequiredTextOrThrow(endTime, "End time");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            cinema.add_Showtime(date, movieID, hallID, startTime, endTime);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 12: Remove a showtime by ID.
                    case 12:
                        if (cinema.getCurrentUser().can(Cinema.REMOVE_SHOWTIME)) {
                            int showtimeID = readPositiveIntegerOrThrow(input, "Enter the ID of the showtime you want to remove: ", "Showtime ID");
                            cinema.remove_Showtime(showtimeID);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 13: Update showtime details by ID.
                    case 13:
                        if (cinema.getCurrentUser().can(Cinema.UPDATE_SHOWTIME)) {
                            int showtimeID = readPositiveIntegerOrThrow(input, "Enter the ID of the showtime you want to update: ", "Showtime ID");
                            int movieID;
                            while (true) {
                                System.out.print("Enter new movie ID for the showtime (Leave empty to keep current): ");
                                String movieIDInput = input.nextLine().trim();
                                try {
                                    movieID = parseOptionalPositiveIntegerOrDefault(movieIDInput, "Movie ID", -1);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            int hallID;
                            while (true) {
                                System.out.print("Enter new hall ID for the showtime (Leave empty to keep current): ");
                                String hallIDInput = input.nextLine().trim();
                                try {
                                    hallID = parseOptionalPositiveIntegerOrDefault(hallIDInput, "Hall ID", -1);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String date;
                            while (true) {
                                System.out.print("Enter new showtime date (YYYY-MM-DD, Leave empty to keep current): ");
                                date = input.nextLine().trim();
                                try {
                                    validateOptionalNormalStringOrThrow(date, "Date");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String startTime;
                            while (true) {
                                System.out.print("Enter new showtime start time (HH:MM, Leave empty to keep current): ");
                                startTime = input.nextLine().trim();
                                try {
                                    validateOptionalNormalStringOrThrow(startTime, "Start time");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            String endTime;
                            while (true) {
                                System.out.print("Enter new showtime end time (HH:MM, Leave empty to keep current): ");
                                endTime = input.nextLine().trim();
                                try {
                                    validateOptionalNormalStringOrThrow(endTime, "End time");
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            cinema.update_Showtime(showtimeID, date, movieID, hallID, startTime, endTime);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 14: Book ticket(s) with customer verification and balance deduction.
                    case 14:
                        if (cinema.getCurrentUser().can(Cinema.BOOK_TICKET)) {
                            while (true) {
                                System.out.print("Enter email of the customer booking the ticket: ");
                                email = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(email);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            if (!cinema.customerExistsByEmail(email)) {
                                System.out.println("Customer not found. Please create the customer first.");
                                break;
                            }

                            String customerPassword;
                            while (true) {
                                customerPassword = readPasswordInput(input, "Enter customer's password: ");
                                try {
                                    validatePasswordOrThrow(customerPassword);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            if (!cinema.verifyCustomerPassword(email, customerPassword)) {
                                System.out.println("Incorrect customer password.");
                                break;
                            }

                            int showtimeID = readPositiveIntegerOrThrow(input, "Enter showtime ID to book ticket for: ", "Showtime ID");
                            int numberOfTickets = readPositiveIntegerOrThrow(input, "Enter number of tickets to book: ", "Number of tickets");

                            Showtime showtime = cinema.findShowtimeById(showtimeID);
                            if (showtime == null) {
                                System.out.println("Invalid showtime.");
                                break;
                            }

                            if (showtime.getAvailableSeats() < numberOfTickets) {
                                System.out.println("Not enough seats available for this showtime.");
                                break;
                            }

                            double totalAmount = numberOfTickets * TICKET_PRICE;
                            if (!cinema.deductCustomerBalance(email, totalAmount)) {
                                System.out.println("Booking failed: insufficient customer balance.");
                                break;
                            }

                            Order createdOrder = cinema.create_Order(email, numberOfTickets, TICKET_PRICE);
                            if (createdOrder == null) {
                                cinema.addCustomerBalance(email, totalAmount);
                                System.out.println("Booking failed: unable to create order.");
                                break;
                            }

                            boolean bookingSuccess = cinema.book_Ticket(createdOrder.getOrderID(), showtimeID, TICKET_PRICE);
                            if (!bookingSuccess) {
                                cinema.addCustomerBalance(email, totalAmount);
                                cinema.remove_Order(createdOrder.getOrderID());
                                System.out.println("Booking failed: amount refunded to customer balance.");
                            }
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 15: Cancel a ticket from an existing order.
                    case 15:
                        if (cinema.getCurrentUser().can(Cinema.CANCEL_BOOKING)) {
                            int orderID = readPositiveIntegerOrThrow(input, "Enter order ID: ", "Order ID");
                            int ticketID = readPositiveIntegerOrThrow(input, "Enter ticket ID: ", "Ticket ID");
                            cinema.cancel_Booking(orderID, ticketID);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 16: Display all orders.
                    case 16:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_ORDERS)) {
                            String customerEmailForOrders;
                            while (true) {
                                System.out.print("Enter customer email to view orders: ");
                                customerEmailForOrders = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(customerEmailForOrders);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            cinema.view_Orders(customerEmailForOrders);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 17: Display all customers.
                    case 17:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_CUSTOMERS)) {
                            String customerEmailForCustomerView;
                            while (true) {
                                System.out.print("Enter customer email to view customer: ");
                                customerEmailForCustomerView = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(customerEmailForCustomerView);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }
                            cinema.view_Customers(customerEmailForCustomerView);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 18: Add balance to an existing customer account.
                    case 18:
                        if (cinema.getCurrentUser().can(Cinema.ADD_CUSTOMER_BALANCE)) {
                            String customerEmailForTopUp;
                            while (true) {
                                System.out.print("Enter customer email to add balance: ");
                                customerEmailForTopUp = input.nextLine().trim();
                                try {
                                    validateEmailOrThrow(customerEmailForTopUp);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            if (!cinema.customerExistsByEmail(customerEmailForTopUp)) {
                                System.out.println("Customer not found. Please create the customer first.");
                                break;
                            }

                            String customerPasswordForTopUp;
                            while (true) {
                                customerPasswordForTopUp = readPasswordInput(input, "Enter customer's password: ");
                                try {
                                    validatePasswordOrThrow(customerPasswordForTopUp);
                                    break;
                                } catch (IllegalArgumentException exception) {
                                    System.out.println(exception.getMessage());
                                }
                            }

                            if (!cinema.verifyCustomerPassword(customerEmailForTopUp, customerPasswordForTopUp)) {
                                System.out.println("Incorrect customer password.");
                                break;
                            }

                            double amountToAdd;
                            while (true) {
                                amountToAdd = readNonNegativeFloatOrThrow(input, "Enter amount to add: ", "Amount");
                                if (amountToAdd > 0) {
                                    break;
                                }
                                System.out.println("Amount must be greater than 0.");
                            }

                            cinema.add_Customer_Balance(customerEmailForTopUp, amountToAdd);
                        } else {
                            System.out.println("You do not have permission to perform this action.");
                        }
                        break;
                    // Case 19: Display all staff accounts and role statistics.
                    case 19:
                        if (cinema.getCurrentUser().can(Cinema.VIEW_STAFF_ACCOUNTS)) {
                            cinema.view_Staff_Accounts();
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
