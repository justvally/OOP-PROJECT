package user;

public abstract class Account implements IAccount {
	private String name;
	private String email;
	private String password;
	private String phoneNumber;
	private boolean isActivated;
	private float salary;
	private String accountType;
	private int accountID;
	private static int accountCounter = 0;

	public Account (String name, String email, String password, String phoneNumber, float salary, String accountType) {
		setName(name);
		setEmail(email);
		setPassword(password);
		setPhoneNumber(phoneNumber);
		setSalaryInternal(salary);
		setAccountType(accountType);
		setActivated(true);
		this.accountID = ++accountCounter;
	}

	@Override
	public String toString() {
		return "Name: " + name + 
			   "\nEmail: " + email + 	
			   "\nPhone Number: " + phoneNumber +
			   "\nAccount ID: " + accountID +
			   "\nAccount Status: " + (isActivated ? "Activated" : "Not Activated");
	}

	@Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        
        Account other = (Account) obj;
        return this.email.equals(other.email);
    }

	// Getters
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

	public boolean isActivated() {
		return isActivated;
	}

	public float getSalary() {
        return salary;
    }

	public String getAccountType() {
        return accountType;
    }

	// Setters
	public void setActivated(boolean isActivated) {
		this.isActivated = isActivated;
	}

	public void setName(String name){
		if (name != null && !name.isEmpty()) {
			this.name = name;
		} else {
			System.out.println("Name cannot be empty.");
		}
	}

	public void setEmail(String email) {
		if (email != null && !email.isEmpty() && email.contains("@")) {
			this.email = email;
		} else {
			System.out.println("Invalid email.");
		}
	}

	public void setPhoneNumber(String phoneNumber) {
		if (phoneNumber != null && (phoneNumber.length() == 9 || phoneNumber.length() == 10) && phoneNumber.matches("\\d+")) {
			this.phoneNumber = phoneNumber;
		} else {
			System.out.println("Phone number must be 9 or 10 digits.");
		}
	}

	public void setPassword(String password) {
		if (password != null && password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$")) {
			this.password = password;
			System.out.println("Your Password is set successfully.");
		} else {
			System.out.println("Your Password must be at least 8 characters, including uppercase, lowercase and number.");
		}
	}

	private void setSalaryInternal(float salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative.");
        }
    }

	public void updateSalary(float salary, Account requester) {
        if (requester.getAccountType().equalsIgnoreCase("Manager")) {
            setSalaryInternal(salary);
        } else {
            System.out.println("Only manager can change salary.");
        }
    }

	public void setAccountType(String type) {
        this.accountType = type;
    }

	// IAccount methods
	@Override
	public boolean login(String email, String password) {
		if (email == null || password == null) return false;

		boolean emailMatch = this.check_Email(email);
    	boolean passwordMatch = this.check_Password(password);

    	if (emailMatch && passwordMatch) {
        	return true;
    	}

    	return false;
	}

	private boolean isValidEmailFormat(String email) {
		return email != null && !email.isEmpty() && email.contains("@");
	}

	private boolean isValidPasswordFormat(String password) {
		return password != null && password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$");
	}

	@Override
	public void logout() {
		System.out.println("Logout successful!");
	}

	@Override
	public boolean register(String name, String email, String password, String phoneNumber) {
		if (name != null && !name.isEmpty() && 
			email != null && !email.isEmpty() && email.contains("@") && 
			password != null && password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$") && 
			phoneNumber != null && (phoneNumber.length() == 9 || phoneNumber.length() == 10) && phoneNumber.matches("\\d+")) {
			return true;
		} else {
			return false;
		}
	}

	public boolean check_Email (String email){
		if (this.getEmail().equals(email)){
			return true;
		} else {
			return false;
		}
	}

	public boolean check_Password (String password){
		if (this.getPassword().equals(password)){
			return true;
		} else {
			return false;
		}
	}

	public abstract boolean can(String action);
}
