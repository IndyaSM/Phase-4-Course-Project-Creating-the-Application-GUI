package courseProject;

public class SavingsAccount extends Account {
	
	    private static final double INTEREST_RATE = 0.02;
	        private static final double SERVICE_CHARGE = 1.00;
	        
	            public SavingsAccount(Customer customer, String accountNumber, double startingBalance) {
	            	        super(customer, accountNumber, startingBalance);
	            }
	            
	                public boolean withdraw(double amount) {
	                	        if (amount <= 0) return false;
	                	        
	                	                double newBalance = balance - amount - SERVICE_CHARGE;
	                	                
	                	                        if (newBalance < 0) {
	                	                        	            return false;
	                	                        }
	                	                        
	                	                                balance = newBalance;
	                	                                        return true;
	                }
	                
	                    public void addInterest() {
	                    	        if (balance > 0) {
	                    	        	            balance += balance * INTEREST_RATE;
	                    	        }
	                    }
	                    
	                        public String toString() {
	                        	        return "Savings Account " + accountNumber + " Balance: $" + String.format(accountNumber,  balance);
	                        }
}