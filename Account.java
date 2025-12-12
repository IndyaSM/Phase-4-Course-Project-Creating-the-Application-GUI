package courseProject;

public abstract class Account {
	
	    protected String accountNumber;
	        protected Customer customer;
	            protected double balance;
	            
	                public Account(Customer customer, String accountNumber, double startingBalance) {
	                	        this.customer = customer;
	                	                this.accountNumber = accountNumber;
	                	                        this.balance = startingBalance;
	                }
	                
	                    public String getAccountNumber() {
	                    	        return accountNumber;
	                    }
	                    
	                        public Customer getCustomer() {
	                        	        return customer;
	                        }
	                        
	                            public double getBalance() {
	                            	        return balance;
	                            }
	                            
	                                public void deposit(double amount) {
	                                	        if (amount <= 0) {
	                                	        	            throw new IllegalArgumentException("Deposit amount must be positive.");
	                                	        }
	                                	                balance += amount;
	                                }
	                                
	                                    public abstract boolean withdraw(double amount);
	                                    
	                                        public abstract void addInterest();
}
