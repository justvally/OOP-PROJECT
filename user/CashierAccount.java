package user;

import system.Cinema;

public class CashierAccount extends Account {

    public CashierAccount(String name, String email, String password, String phoneNumber, float salary) {
        super(name, email, password, phoneNumber, salary, "Cashier");
    }

    public CashierAccount(Account a1) {
        super(a1.getName(), a1.getEmail(), a1.getPassword(), a1.getPhoneNumber(), a1.getSalary(), a1.getAccountType());
    }
    
    @Override
    public boolean can(String action) {
        if (action.equals(Cinema.VIEW_MOVIES) || 
            action.equals(Cinema.BOOK_TICKET) || 
            action.equals(Cinema.VIEW_SHOWTIMES) || 
            action.equals(Cinema.CANCEL_BOOKING) ||
            action.equals(Cinema.CREATE_CUSTOMER) ||
            action.equals(Cinema.ADD_CUSTOMER_BALANCE) || 
            action.equals(Cinema.VIEW_CUSTOMERS) ||
            action.equals(Cinema.VIEW_ORDERS) ||
            action.equals(Cinema.LOG_OUT)) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + "\nRole: Cashier";
    }

}
