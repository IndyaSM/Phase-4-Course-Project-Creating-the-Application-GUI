package courseProject;

import javax.swing.SwingUtilities;

public class BankAcctApp {
	    public static void main(String[] args) {
	    	
	    	        SwingUtilities.invokeLater(new Runnable() {
	    	        	            public void run() {
	    	        	            	                Bank bank = new Bank();
	    	        	            	                                new BankGUI(bank);
	    	        	            }
	    	        });
	    	        
	    }
}
