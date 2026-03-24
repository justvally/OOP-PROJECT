package other;

import java.util.ArrayList; 

public class Order {

	private static int orderCounter = 0;

	private int orderID;
	private Customer customer;
    private ArrayList<Ticket> tickets;
	private int ticketsCount;
	private double totalAmount;
	private boolean isPaid;
	private boolean isCancelled;

	public Order(Customer customer, int ticketsCount, double pricePerTicket) {
		this.orderID = ++orderCounter;
        this.tickets = new ArrayList<>();
		this.ticketsCount = ticketsCount;
		this.totalAmount = ticketsCount * pricePerTicket;
		this.isPaid = false;
		setCustomer(customer);
	}

	@Override
	public String toString() {
		return "--- Order ID: " + orderID + " ---\n" +
			   "Customer: " + customer.getName() + " (ID: " + customer.getCustomerID() + ")\n" +
			   "Tickets Count: " + ticketsCount + "\n" +
			   "Total Amount: $" + totalAmount + "\n" +
			   "Payment Status: " + (isPaid ? "PAID" : "UNPAID") + "\n" +
			   "--------------------\n";
	}

	public String generateOrderReceipt() {
		String receipt = toString() + "\n--- Ticket(s) ---\n";
		if (tickets.isEmpty()) {
			receipt += "- No tickets in this order\n";
		} else {
			for (Ticket ticket : tickets) {
				receipt += "- Ticket ID : " + ticket.getTicketID() +
						   " | " + ticket.getShowtime().getMovie().getTitle() +
                           " | " + ticket.getShowtime().getDate() +
						   " | $" + ticket.getPrice() + "\n";
			}
		}

		receipt += "\nTotal Amount: $" + totalAmount + "\n" +
				  "===================================";
		return receipt;
	}

	public int getOrderID() {
		return orderID;
	}

	public Customer getCustomer() {
		return customer;
	}

	public ArrayList<Ticket> getTickets() {
		return tickets;
	}

	public int getTicketsCount() {
		return ticketsCount;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public boolean isPaid() {
		return isPaid;
	}

	public static int getOrderCounter() {
		return orderCounter;
	}

	public boolean isCancelled() {
		return isCancelled;
	}

	public void setCustomer(Customer customer) {
		if (customer != null) {
			this.customer = customer;
		} else {
			System.out.println("Customer cannot be null.");
		}
	}

	public void setPaid(boolean isPaid) {
		this.isPaid = isPaid;
	}

	public void addTicket(Ticket ticket) {
		if (ticket != null) {
			tickets.add(ticket);
			totalAmount += ticket.getPrice();
		} else {
			System.out.println("Ticket cannot be null.");
		}
	}

	public boolean removeTicket(int ticketID) {
		Ticket ticketToRemove = null;

		for (Ticket ticket : tickets) {
			if (ticket.getTicketID() == ticketID) {
				ticketToRemove = ticket;
				break;
			}
		}

		if (ticketToRemove != null) {
			tickets.remove(ticketToRemove);
			totalAmount -= ticketToRemove.getPrice();
			if (totalAmount < 0) {
				totalAmount = 0;
			}
			return true;
		}

		return false;
	}

	public void clearOrder() {
		tickets.clear();
		totalAmount = 0.0;
		isPaid = false;
		isCancelled = false;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}

		Order other = (Order) obj;
		return this.orderID == other.orderID;
	}
}
