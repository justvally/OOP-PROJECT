package system;

import java.util.ArrayList;
import other.Customer;
import other.Movie;
import other.Order;
import other.Showtime;
import other.Ticket;
import user.Account;
import user.AdminAccount;
import user.CashierAccount;

public class Cinema {

    @FunctionalInterface
    private interface AccountStatusChecker {
        boolean checkStatus(Account account);
    }

    @FunctionalInterface
    private interface StaffFilter {
        boolean filterByRole(Account account);
    }

    public static final String LOG_OUT = "Log out";
    public static final String CREATE_CUSTOMER = "Create customer";
    public static final String CREATE_STAFF_ACCOUNT = "Create staff account";
    public static final String VIEW_MOVIES = "View movies";
    public static final String VIEW_SHOWTIMES = "View showtimes";
    public static final String BOOK_TICKET = "Book ticket";
    public static final String CANCEL_BOOKING = "Cancel booking";
    public static final String ADD_MOVIE = "Add movie";
    public static final String REMOVE_MOVIE = "Remove movie";
    public static final String UPDATE_MOVIE = "Update movie";
    public static final String ADD_SHOWTIME = "Add showtime";
    public static final String REMOVE_SHOWTIME = "Remove showtime";
    public static final String UPDATE_SHOWTIME = "Update showtime";
    public static final String UPDATE_STAFF_ACCOUNT = "Update staff account";
    public static final String DELETE_STAFF_ACCOUNT = "Delete staff account";
    public static final String VIEW_STAFF_ACCOUNTS = "View staff accounts";
    public static final String VIEW_ORDERS = "View orders";
    public static final String VIEW_CUSTOMERS = "View customers";
    public static final String ADD_CUSTOMER_BALANCE = "Add customer balance";

    private ArrayList<String> actions;
    private String name;
    private String address;

    private ArrayList<Account> accounts;
    private ArrayList<Movie> movies;
    private ArrayList<Showtime> showtimes;
    private ArrayList<Order> orders;
    private ArrayList<Customer> customers;

    private Account currentUser;

    public Cinema(String name, String address) {
        this.name = name;
        this.address = address;

        this.actions = new ArrayList<>();
        this.actions.add(LOG_OUT);
        this.actions.add(CREATE_CUSTOMER);
        this.actions.add(CREATE_STAFF_ACCOUNT);
        this.actions.add(UPDATE_STAFF_ACCOUNT);
        this.actions.add(DELETE_STAFF_ACCOUNT);
        this.actions.add(VIEW_MOVIES);
        this.actions.add(ADD_MOVIE);
        this.actions.add(REMOVE_MOVIE);
        this.actions.add(UPDATE_MOVIE);
        this.actions.add(VIEW_SHOWTIMES);
        this.actions.add(ADD_SHOWTIME);
        this.actions.add(REMOVE_SHOWTIME);
        this.actions.add(UPDATE_SHOWTIME);
        this.actions.add(BOOK_TICKET);
        this.actions.add(CANCEL_BOOKING);
        this.actions.add(VIEW_ORDERS);
        this.actions.add(VIEW_CUSTOMERS);
        this.actions.add(ADD_CUSTOMER_BALANCE);
        this.actions.add(VIEW_STAFF_ACCOUNTS);

        this.accounts = new ArrayList<>();
        this.movies = new ArrayList<>();
        this.showtimes = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.currentUser = null;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public ArrayList<Showtime> getShowtimes() {
        return showtimes;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public Account getCurrentUser() {
        return currentUser;
    }

    public ArrayList<String> getActions() {
        return actions;
    }

    public void seed_Data() {
        Account manager = new Account("Manager", "manager@example.com", "Manager123", "0123456789", 7000.0f, "Manager") {
            @Override
            public boolean can(String action) {
                return true;
            }
        };
        Account admin = new AdminAccount("Admin", "admin@example.com", "Admin1234", "0123456790", 4500.0f);
        Account cashier = new CashierAccount("Cashier", "cashier@example.com", "Cashier123", "0123456791", 3000.0f);

        manager.setActivated(true);
        admin.setActivated(true);
        cashier.setActivated(true);

        accounts.add(manager);
        accounts.add(admin);
        accounts.add(cashier);

        customers.add(new Customer("Kuyhong", "kuyhong@example.com", "John1234", "0123456792", 50.0, "Admin"));

        movies.add(new Movie("Inception", "Sci-Fi", 148, 8.8, "Christopher Nolan"));
        movies.add(new Movie("Avengers Endgame", "Action", 181, 8.4, "Russo Brothers"));

        showtimes.add(new Showtime("2026-03-24", movies.get(0), 1, "10:00", "12:30"));
        showtimes.add(new Showtime("2026-03-24", movies.get(1), 2, "14:00", "17:10"));
    }

    public void create_Customer(String name, String email, String password, String phoneNumber, double balance) {
        if (currentUser != null && currentUser.can(CREATE_CUSTOMER)) {
            Customer newCustomer = new Customer(name, email, password, phoneNumber, balance, currentUser.getName());
            customers.add(newCustomer);
            System.out.println("Customer created successfully.");
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void add_Customer_Balance(String email, double amount) {
        if (currentUser != null && currentUser.can(ADD_CUSTOMER_BALANCE)) {
            Customer customer = findCustomerByEmail(email);
            if (customer == null) {
                System.out.println("Customer not found.");
                return;
            }

            if (amount <= 0) {
                System.out.println("Amount must be greater than 0.");
                return;
            }

            customer.addBalance(amount);
            System.out.println("Balance added successfully. New balance: $" + customer.getBalance());
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void create_Staff_Account(String name, String email, String password, String phoneNumber, String position, float salary) {
        if (currentUser != null && currentUser.can(CREATE_STAFF_ACCOUNT)) {
            Account newAccount;
            if (position.equalsIgnoreCase("Cashier")) {
                newAccount = new CashierAccount(name, email, password, phoneNumber, salary);
            } else if (position.equalsIgnoreCase("Admin")) {
                newAccount = new AdminAccount(name, email, password, phoneNumber, salary);
            } else if (position.equalsIgnoreCase("Manager")) {
                newAccount = new Account(name, email, password, phoneNumber, salary, "Manager") {
                    @Override
                    public boolean can(String action) {
                        return true;
                    }
                };
            } else {
                System.out.println("Invalid position. Please choose Cashier, Admin, or Manager.");
                return;
            }

            newAccount.setActivated(true);
            if (newAccount.register(name, email, password, phoneNumber)) {
                accounts.add(newAccount);
                System.out.println("Staff account created successfully.");
            } else {
                System.out.println("Invalid staff data.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void view_Movies() {
        if (currentUser != null && currentUser.can(VIEW_MOVIES)) {
            if (movies.isEmpty()) {
                System.out.println("No movies available.");
                return;
            }
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void view_Showtimes() {
        if (currentUser != null && currentUser.can(VIEW_SHOWTIMES)) {
            if (showtimes.isEmpty()) {
                System.out.println("No showtimes available.");
                return;
            }
            for (Showtime showtime : showtimes) {
                System.out.println(showtime);
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public Order create_Order(String customerEmail, int numberOfTickets, double pricePerTicket) {
        Customer customer = findCustomerByEmail(customerEmail);
        if (customer == null) {
            System.out.println("Invalid customer.");
            return null;
        }
        Order newOrder = new Order(customer, numberOfTickets, pricePerTicket);
        orders.add(newOrder);
        System.out.println("Order created with ID: " + newOrder.getOrderID());
        return newOrder;
    }

    public boolean book_Ticket(int orderID, int showtimeID, double price) {
        if (currentUser != null && currentUser.can(BOOK_TICKET)) {
            Order order = findOrderById(orderID);
            if (order == null) {
                System.out.println("Invalid order.");
                return false;
            }

            Showtime showtime = findShowtimeById(showtimeID);
            if (showtime == null) {
                System.out.println("Invalid showtime.");
                return false;
            }

            if (showtime.getAvailableSeats() < order.getTicketsCount()) {
                System.out.println("Not enough seats available for this showtime.");
                return false;
            }

            showtime.book_Seat(order.getTicketsCount());
            for (int i = 0; i < order.getTicketsCount(); i++) {
                Ticket newTicket = new Ticket(showtime, price);
                order.addTicket(newTicket);
            }

            if (!orders.contains(order)) {
                orders.add(order);
            }

            order.setPaid(true);

            System.out.println("Ticket(s) booked and added to order ID: " + order.getOrderID());
            if (order.isPaid()) {
                System.out.println(order.generateOrderReceipt());
            }
            return true;
        } else {
            System.out.println("You do not have permission to perform this action.");
            return false;
        }
    }

    public void cancel_Booking(int orderID, int ticketID) {
        if (currentUser != null && currentUser.can(CANCEL_BOOKING)) {
            Order targetOrder = findOrderById(orderID);
            if (targetOrder == null) {
                System.out.println("Order not found.");
                return;
            }

            Ticket targetTicket = findTicketInOrder(targetOrder, ticketID);
            if (targetTicket == null) {
                System.out.println("Ticket not found.");
                return;
            }

            double refundedAmount = targetTicket.getPrice();
            targetTicket.getShowtime().cancel_Booked_Seat();
            boolean removed = targetOrder.removeTicket(ticketID);
            if (!removed) {
                System.out.println("Ticket cancellation failed.");
                return;
            }

            targetOrder.getCustomer().addBalance(refundedAmount);
            System.out.println("Refunded amount: $" + refundedAmount + " to customer balance.");

            if (targetOrder.getTickets().isEmpty()) {
                orders.remove(targetOrder);
                System.out.println("Ticket cancelled. Order ID " + orderID + " is now empty and removed.");
            } else {
                System.out.println("Ticket cancelled from order ID " + orderID + ". Remaining tickets: " + targetOrder.getTickets().size());
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void add_Movie(String title, String genre, int duration, double rating, String director) {
        if (currentUser != null && currentUser.can(ADD_MOVIE)) {
            movies.add(new Movie(title, genre, duration, rating, director));
            System.out.println("Movie added successfully.");
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void remove_Movie(int movieID) {
        if (currentUser != null && currentUser.can(REMOVE_MOVIE)) {
            Movie movieToRemove = null;
            for (Movie movie : movies) {
                if (movie.getMovieID() == movieID) {
                    movieToRemove = movie;
                    break;
                }
            }
            if (movieToRemove != null) {
                movies.remove(movieToRemove);
                System.out.println("Movie removed.");
            } else {
                System.out.println("Movie not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void update_Movie(int movieID, String title, String genre, int duration, double rating, String director) {
        if (currentUser != null && currentUser.can(UPDATE_MOVIE)) {
            Movie movieToUpdate = null;
            for (Movie movie : movies) {
                if (movie.getMovieID() == movieID) {
                    movieToUpdate = movie;
                    break;
                }
            }
            if (movieToUpdate != null) {
                if (title != null && !title.trim().isEmpty()) {
                    // no setTitle in Movie, keep as-is
                }
                if (genre != null && !genre.trim().isEmpty()) {
                    movieToUpdate.setGenre(genre.trim());
                }
                if (duration > 0) {
                    movieToUpdate.setDuration(duration);
                }
                if (rating >= 0) {
                    movieToUpdate.setRating(rating);
                }
                if (director != null && !director.trim().isEmpty()) {
                    movieToUpdate.setDirector(director.trim());
                }
                System.out.println("Movie updated.");
            } else {
                System.out.println("Movie not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void add_Showtime(String date, int movieID, int hallNumber, String startTime, String endTime) {
        if (currentUser != null && currentUser.can(ADD_SHOWTIME)) {
            Movie movie = null;
            for (Movie m : movies) {
                if (m.getMovieID() == movieID) {
                    movie = m;
                    break;
                }
            }

            if (movie != null) {
                Showtime newShowtime = new Showtime(date, movie, hallNumber, startTime, endTime);
                showtimes.add(newShowtime);
                System.out.println("Showtime added.");
            } else {
                System.out.println("Movie not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void remove_Showtime(int showtimeID) {
        if (currentUser != null && currentUser.can(REMOVE_SHOWTIME)) {
            Showtime showtimeToRemove = null;
            for (Showtime showtime : showtimes) {
                if (showtime.getShowtimeID() == showtimeID) {
                    showtimeToRemove = showtime;
                    break;
                }
            }
            if (showtimeToRemove != null) {
                showtimes.remove(showtimeToRemove);
                System.out.println("Showtime removed.");
            } else {
                System.out.println("Showtime not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void update_Showtime(int showtimeID, String date, int movieID, int hallNumber, String startTime, String endTime) {
        if (currentUser != null && currentUser.can(UPDATE_SHOWTIME)) {
            Showtime showtimeToUpdate = null;
            for (Showtime showtime : showtimes) {
                if (showtime.getShowtimeID() == showtimeID) {
                    showtimeToUpdate = showtime;
                    break;
                }
            }

            if (showtimeToUpdate != null) {
                if (date != null && !date.trim().isEmpty()) {
                    showtimeToUpdate.setDate(date.trim());
                }
                if (movieID > 0) {
                    Movie movie = null;
                    for (Movie m : movies) {
                        if (m.getMovieID() == movieID) {
                            movie = m;
                            break;
                        }
                    }
                    if (movie != null) {
                        showtimeToUpdate.setMovie(movie);
                    }
                }
                if (hallNumber > 0) {
                    showtimeToUpdate.setHallNumber(hallNumber);
                }
                if (startTime != null && !startTime.trim().isEmpty()) {
                    showtimeToUpdate.setStartTime(startTime.trim());
                }
                if (endTime != null && !endTime.trim().isEmpty()) {
                    showtimeToUpdate.setEndTime(endTime.trim());
                }
                System.out.println("Showtime updated.");
            } else {
                System.out.println("Showtime not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void update_Staff_Account(String name, String email, String currentPassword, String password, String phoneNumber) {
        if (currentUser != null && currentUser.can(UPDATE_STAFF_ACCOUNT)) {
            Account accountToUpdate = find_Account(email);
            if (accountToUpdate == null) {
                System.out.println("Account not found.");
                return;
            }

            if (!accountToUpdate.login(email, currentPassword)) {
                System.out.println("Current password is incorrect. Account update denied.");
                return;
            }

            if (name != null && !name.trim().isEmpty()) {
                accountToUpdate.setName(name.trim());
            }
            if (password != null && !password.trim().isEmpty()) {
                accountToUpdate.setPassword(password.trim());
            }
            if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
                accountToUpdate.setPhoneNumber(phoneNumber.trim());
            }
            System.out.println("Account updated.");
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void delete_Staff_Account(String email) {
        if (currentUser != null && currentUser.can(DELETE_STAFF_ACCOUNT)) {
            Account accountToDelete = find_Account(email);
            if (accountToDelete != null) {
                accounts.remove(accountToDelete);
                System.out.println("Account deleted.");
            } else {
                System.out.println("Account not found.");
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void view_Staff_Accounts() {
        if (currentUser != null && currentUser.can(VIEW_STAFF_ACCOUNTS)) {
            if (accounts.isEmpty()) {
                System.out.println("No staff accounts available.");
                return;
            }

            for (Account account : accounts) {
                String role = account.getAccountType();
                if (!"Cashier".equalsIgnoreCase(role) && !"Admin".equalsIgnoreCase(role) && !"Manager".equalsIgnoreCase(role)) {
                    continue;
                }
                System.out.println(account);
            }

            getStaffStatistics();
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void login_Account(Account account) {
        AccountStatusChecker statusChecker = (targetAccount) -> targetAccount != null && targetAccount.isActivated();

        if (!statusChecker.checkStatus(account)) {
            System.out.println("Account is not activated. Please contact the administrator.");
            return;
        }

        currentUser = account;
    }

    public void logout_Account() {
        if (currentUser != null) {
            currentUser.logout();
            currentUser = null;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }

    public Showtime findShowtimeById(int showtimeID) {
        for (Showtime showtime : showtimes) {
            if (showtime.getShowtimeID() == showtimeID) {
                return showtime;
            }
        }
        return null;
    }

    public Account find_Account(String email) {
        if (email == null) {
            return null;
        }

        for (Account account : accounts) {
            if (account.check_Email(email.trim())) {
                return account;
            }
        }
        return null;
    }

    private Customer findCustomerByEmail(String email) {
        if (email == null) {
            return null;
        }

        for (Customer customer : customers) {
            if (customer.getEmail().equals(email.trim())) {
                return customer;
            }
        }
        return null;
    }

    public boolean customerExistsByEmail(String email) {
        return findCustomerByEmail(email) != null;
    }

    public boolean verifyCustomerPassword(String email, String password) {
        Customer customer = findCustomerByEmail(email);
        if (customer == null || password == null) {
            return false;
        }

        return customer.getPassword() != null && customer.getPassword().equals(password.trim());
    }

    public boolean deductCustomerBalance(String email, double amount) {
        Customer customer = findCustomerByEmail(email);
        if (customer == null) {
            return false;
        }

        return customer.deductBalance(amount);
    }

    public boolean addCustomerBalance(String email, double amount) {
        Customer customer = findCustomerByEmail(email);
        if (customer == null || amount <= 0) {
            return false;
        }

        customer.addBalance(amount);
        return true;
    }

    private Order findOrderById(int orderID) {
        for (Order order : orders) {
            if (order.getOrderID() == orderID) {
                return order;
            }
        }
        return null;
    }

    public Order findOrderByCustomerEmail(String email) {
        if (email == null) {
            return null;
        }

        for (Order order : orders) {
            if (order.getCustomer().getEmail().equals(email.trim())) {
                return order;
            }
        }
        return null;
    }

    public void remove_Order(int orderID) {
        Order order = findOrderById(orderID);
        if (order != null) {
            orders.remove(order);
        }
    }

    private Ticket findTicketInOrder(Order order, int ticketID) {
        for (Ticket ticket : order.getTickets()) {
            if (ticket.getTicketID() == ticketID) {
                return ticket;
            }
        }
        return null;
    }

    public void view_Orders(String customerEmail) {
        if (currentUser != null && currentUser.can(VIEW_ORDERS)) {
            if (orders.isEmpty()) {
                System.out.println("No orders available.");
                return;
            }

            if (customerEmail == null || customerEmail.trim().isEmpty()) {
                System.out.println("Customer email is required.");
                return;
            }

            boolean found = false;
            for (Order order : orders) {
                if (order.getCustomer().getEmail().equalsIgnoreCase(customerEmail.trim())) {
                    order.generateOrderReceipt();
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No orders found for email: " + customerEmail.trim());
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void view_Customers(String email) {
        if (currentUser != null && currentUser.can(VIEW_CUSTOMERS)) {
            if (customers.isEmpty()) {
                System.out.println("No customers available.");
                return;
            }

            if (email == null || email.trim().isEmpty()) {
                System.out.println("Customer email is required.");
                return;
            }

            boolean found = false;
            for (Customer customer : customers) {
                if (customer.getEmail().equalsIgnoreCase(email.trim())) {
                    System.out.println(customer);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No customer found for email: " + email.trim());
            }
        } else {
            System.out.println("You do not have permission to perform this action.");
        }
    }

    public void getStaffStatistics() {
        // Functional interface for filtering cashiers
        StaffFilter isCashier = (account) -> "Cashier".equalsIgnoreCase(account.getAccountType());
        
        // Functional interface for filtering admins
        StaffFilter isAdmin = (account) -> "Admin".equalsIgnoreCase(account.getAccountType());

        int totalCashiers = 0;
        int totalAdmins = 0;

        for (Account account : accounts) {
            if (isCashier.filterByRole(account)) {
                totalCashiers++;
            } else if (isAdmin.filterByRole(account)) {
                totalAdmins++;
            }
        }

        int totalStaffs = totalCashiers + totalAdmins;

        System.out.println("=== Staff Role Statistics ===");
        System.out.println("Total Staffs: " + totalStaffs);
        System.out.println("Total Admins: " + totalAdmins);
        System.out.println("Total Cashiers: " + totalCashiers);
    }
}


