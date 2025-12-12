package courseProject;

public class CheckingAccount extends Account {
	
	    private static final double SERVICE_CHARGE = 1.00;
	        private static final double OVERDRAFT_FEE = 35.00;
	            private static final double INTEREST_RATE = 0.01;
	            
	                public CheckingAccount(Customer customer, String accountNumber, double startingBalance) {
	                	        super(customer, accountNumber, startingBalance);
	                }
	                
	                    public boolean withdraw(double amount) {
	                    	        if (amount <= 0) return false;
	                    	        
	                    	                double newBalance = balance - amount - SERVICE_CHARGE;
	                    	                
	                    	                        if (newBalance < 0) {
	                    	                        	            newBalance -= OVERDRAFT_FEE;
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
	                            	        return "Checking Account " + accountNumber + " Balance: $" + String.format("%.2f",  balance);
	                            }
}	                    	                        