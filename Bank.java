package courseProject;

import java.util.HashMap;

public class Bank {
	
	private HashMap<String, Customer> customers;
	private HashMap<String, Account> accounts;
	
	public Bank() {
		customers = new HashMap<>();
		accounts = new HashMap<>();
	}
	
	// Add a customer and their account to the bank
	public void addCustomerWithAccount(Customer customer, Account account) {
		String id = customer.getCustomerId();
		customers.put(id,  customer);
		accounts.put(id,  account);
	}
	
	// Get a Customer object by ID
	public Customer getCustomer(String customerId) {
		return customers.get(customerId);
	}
	
	//  This is the method your GUI is trying to use
	public Account getAccount(String customerId) {
		return accounts.get(customerId);
	}
	
	// Optional helpers (may or may not be used by your GUI, but good to have)
	
	public boolean hasCustomer(String customerId) {
		return customers.containsKey(customerId);
	}
	
	public boolean hasAccount(String customerId) {
		return accounts.containsKey(customerId);
	}
}
