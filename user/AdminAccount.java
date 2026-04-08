package user;

import system.Cinema;

public class AdminAccount extends Account {

    public AdminAccount(String name, String email, String password, String phoneNumber, float salary) {
        super(name, email, password, phoneNumber, salary, "Admin");
    }

    public AdminAccount(Account a1) {
        super(a1.getName(), a1.getEmail(), a1.getPassword(), a1.getPhoneNumber(), a1.getSalary(), a1.getAccountType());
    }

    @Override
    public boolean can(String action) {
        if (action.equals(Cinema.VIEW_MOVIES) || 
            action.equals(Cinema.ADD_MOVIE) || 
            action.equals(Cinema.REMOVE_MOVIE) ||
            action.equals(Cinema.UPDATE_MOVIE) ||
            action.equals(Cinema.VIEW_SHOWTIMES) ||
            action.equals(Cinema.ADD_SHOWTIME) ||
            action.equals(Cinema.REMOVE_SHOWTIME) ||
            action.equals(Cinema.UPDATE_SHOWTIME) ||
            action.equals(Cinema.VIEW_STAFF_ACCOUNTS) ||
            action.equals(Cinema.CREATE_STAFF_ACCOUNT) ||
            action.equals(Cinema.DELETE_STAFF_ACCOUNT) ||
            action.equals(Cinema.UPDATE_STAFF_ACCOUNT) ||
            action.equals(Cinema.LOG_OUT) ) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + "\nRole: Admin";
    }

}
