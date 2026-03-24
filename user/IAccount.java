package user;

public interface IAccount {
    boolean login(String email, String password);
    void logout();
    boolean register(String name, String email, String password, String phoneNumber);
    
    boolean can (String action);
}