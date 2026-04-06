package other;

public class Customer {

	private static int customerCounter = 0;

	private int customerID;
	private String name;
	private String email;
	private String password;
	private String phoneNumber;
	private double balance;
	private String createdBy;

	public Customer(String name, String email, String password, String phoneNumber, double balance, String createdBy) {
		this.customerID = ++customerCounter;
		setName(name);
		setEmail(email);
		setPassword(password);
		setPhoneNumber(phoneNumber);
		setBalance(balance);
		this.createdBy = createdBy;
	}

	@Override
	public String toString() {
		return "--- Customer ID: " + customerID + " ---\n" +
			   "Name: " + name + "\n" +
			   "Email: " + email + "\n" +
			   "Phone Number: " + phoneNumber + "\n" +
			   "Balance: $" + balance + "\n" +
			   "Created By: " + createdBy + "\n" +
			   "--------------------\n";
	}

	public int getCustomerID() {
		return customerID;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public double getBalance() {
		return balance;
	}

	public static int getCustomerCounter() {
		return customerCounter;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		if (createdBy != null && !createdBy.trim().isEmpty()) {
			this.createdBy = createdBy.trim();
		} else {
			System.out.println("Created by cannot be empty.");
		}
	}

	public void setName(String name) {
		if (name != null && !name.trim().isEmpty()) {
			this.name = name.trim();
		} else {
			System.out.println("Name cannot be empty.");
		}
	}

	public void setEmail(String email) {
		if (email != null && !email.trim().isEmpty() && email.contains("@")) {
			this.email = email.trim();
		} else {
			System.out.println("Invalid email.");
		}
	}

	public void setPassword(String password) {
		if (password != null && !password.trim().isEmpty()) {
			this.password = password.trim();
		} else {
			System.out.println("Password cannot be empty.");
		}
	}

	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber != null &&
			(phoneNumber.length() == 9 || phoneNumber.length() == 10) &&
			phoneNumber.matches("\\d+")) {
			this.phoneNumber = phoneNumber;
		} else {
			System.out.println("Phone number must be 9 or 10 digits.");
		}
	}

	public void setBalance(double balance) {
		if (balance >= 0) {
			this.balance = balance;
		} else {
			System.out.println("Balance cannot be negative.");
		}
	}

	public void addBalance(double amount) {
		if (amount > 0) {
			balance += amount;
		} else {
			System.out.println("Amount must be greater than 0.");
		}
	}

	public boolean deductBalance(double amount) {
		if (amount <= 0) {
			System.out.println("Amount must be greater than 0.");
			return false;
		}

		if (balance < amount) {
			System.out.println("Insufficient balance.");
			return false;
		}

		balance -= amount;
		return true;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}

		Customer other = (Customer) obj;
		return this.customerID == other.customerID;
	}
}
