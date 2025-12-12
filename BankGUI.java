package courseProject;

import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {
	
	    private Bank bank;
	    
	        private JTextField txtCustomerId;
	            private JTextField txtFirstName;
	                private JTextField txtLastName;
	                    private JTextField txtStreet;
	                        private JTextField txtCity;
	                            private JTextField txtZip;
	                                private JTextField txtStartingBalance;
	                                
	                                    private JComboBox<String> cboState;
	                                    
	                                        private JRadioButton rbChecking;
	                                            private JRadioButton rbSavings;
	                                            
	                                                private JLabel lblStatus;
	                                                
	                                                    public BankGUI(Bank bank) {
	                                                    	        this.bank = bank;
	                                                    	                setTitle("Banking Application - Phase 4 GUI");
	                                                    	                        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	                                                    	                                buildUI();
	                                                    	                                        pack();
	                                                    	                                                setLocationRelativeTo(null);
	                                                    	                                                        setVisible(true);
	                                                    }
	                                                    
	                                                        private void buildUI() {
	                                                        	
	                                                        	        setLayout(new BorderLayout());
	                                                        	        
	                                                        	                JPanel form = new JPanel(new GridLayout(8, 2, 5, 5));
	                                                        	                
	                                                        	                        txtCustomerId = new JTextField();
	                                                        	                                txtFirstName = new JTextField();
	                                                        	                                        txtLastName = new JTextField();
	                                                        	                                                txtStreet = new JTextField();
	                                                        	                                                        txtCity = new JTextField();
	                                                        	                                                                txtZip = new JTextField();
	                                                        	                                                                        txtStartingBalance = new JTextField();
	                                                        	                                                                        
	                                                        	                                                                                cboState = new JComboBox<String>(new String[] {"CT", "NY", "MA", "RI", "NJ"});
	                                                        	                                                                                
	                                                        	                                                                                        form.add(new JLabel("Customer ID:"));
	                                                        	                                                                                                form.add(txtCustomerId);
	                                                        	                                                                                                
	                                                        	                                                                                                        form.add(new JLabel("First Name:"));
	                                                        	                                                                                                                form.add(txtFirstName);
	                                                        	                                                                                                                
	                                                        	                                                                                                                        form.add(new JLabel("Last Name:"));
	                                                        	                                                                                                                                form.add(txtLastName);
	                                                        	                                                                                                                                
	                                                        	                                                                                                                                        form.add(new JLabel("Street:"));
	                                                        	                                                                                                                                                form.add(txtStreet);
	                                                        	                                                                                                                                                
	                                                        	                                                                                                                                                        form.add(new JLabel("City:"));
	                                                        	                                                                                                                                                                form.add(txtCity);
	                                                        	                                                                                                                                                                
	                                                        	                                                                                                                                                                        form.add(new JLabel("State:"));
	                                                        	                                                                                                                                                                                form.add(cboState);
	                                                        	                                                                                                                                                                                
	                                                        	                                                                                                                                                                                        form.add(new JLabel("ZIP:"));       
																																																														form.add(txtZip);
	                                                        	                                                                                                                                                                                        
	                                                        	                                                                                                                                                                                                form.add(new JLabel("Starting Balance:"));
	                                                        	                                                                                                                                                                                                        form.add(txtStartingBalance);
	                                                        	                                                                                                                                                                                                        
	                                                        	                                                                                                                                                                                                                add(form, BorderLayout.CENTER);
	                                                        	                                                                                                                                                                                                                
	                                                        	                                                                                                                                                                                                                        JPanel accountPanel = new JPanel();
	                                                        	                                                                                                                                                                                                                                accountPanel.setBorder(BorderFactory.createTitledBorder("Account Type"));
	                                                        	                                                                                                                                                                                                                                
	                                                        	                                                                                                                                                                                                                                        rbChecking = new JRadioButton("Checking", true);
	                                                        	                                                                                                                                                                                                                                                rbSavings = new JRadioButton("Savings");
	                                                        	                                                                                                                                                                                                                                                
	                                                        	                                                                                                                                                                                                                                                        ButtonGroup group = new ButtonGroup();
	                                                        	                                                                                                                                                                                                                                                                group.add(rbChecking);
	                                                        	                                                                                                                                                                                                                                                                        group.add(rbSavings);
	                                                        	                                                                                                                                                                                                                                                                        
	                                                        	                                                                                                                                                                                                                                                                                accountPanel.add(rbChecking);
	                                                        	                                                                                                                                                                                                                                                                                        accountPanel.add(rbSavings);
	                                                        	                                                                                                                                                                                                                                                                                        
	                                                        	                                                                                                                                                                                                                                                                                                add(accountPanel, BorderLayout.EAST);
	                                                        	                                                                                                                                                                                                                                                                                                
	                                                        	                                                                                                                                                                                                                                                                                                        JPanel bottom = new JPanel(new BorderLayout());
	                                                        	                                                                                                                                                                                                                                                                                                                JPanel buttons = new JPanel(new FlowLayout());
	                                                        	                                                                                                                                                                                                                                                                                                                
	                                                        	                                                                                                                                                                                                                                                                                                                        JButton btnAdd = new JButton("Add New Customer & Account");
	                                                        	                                                                                                                                                                                                                                                                                                                                JButton btnDisplay = new JButton("Display Customer Info");
	                                                        	                                                                                                                                                                                                                                                                                                                                        JButton btnTransaction = new JButton("Perform Transaction");
	                                                        	                                                                                                                                                                                                                                                                                                                                                JButton btnInterest = new JButton("Add Interest");
	                                                        	                                                                                                                                                                                                                                                                                                                                                	JButton btnClear = new JButton("Clear");
        buttons.add(btnAdd);
                buttons.add(btnDisplay);
                        buttons.add(btnTransaction);
                                buttons.add(btnInterest);
                                        buttons.add(btnClear);
                                        
                                                bottom.add(buttons, BorderLayout.NORTH);
                                                
                                                        lblStatus = new JLabel("Ready.");
                                                                bottom.add(lblStatus, BorderLayout.SOUTH);
                                                                
                                                                        add(bottom, BorderLayout.SOUTH);
                                                                        
                                                                                btnAdd.addActionListener(e -> addCustomer());
                                                                                        btnDisplay.addActionListener(e -> displayCustomer());
                                                                                                btnTransaction.addActionListener(e -> transaction());
                                                                                                        btnInterest.addActionListener(e -> interest());
                                                                                                                btnClear.addActionListener(e -> clear());
	                                                        }
	                                                        
	                                                            private void addCustomer() {
	                                                            	        try {
	                                                            	        	            String id = txtCustomerId.getText().trim();
	                                                            	        	                        String first = txtFirstName.getText().trim();
	                                                            	        	                                    String last = txtLastName.getText().trim();
	                                                            	        	                                                String street = txtStreet.getText().trim();
	                                                            	        	                                                            String city = txtCity.getText().trim();
	                                                            	        	                                                                        String zip = txtZip.getText().trim();
	                                                            	        	                                                                                    String state = cboState.getSelectedItem().toString();
	                                                            	        	                                                                                                double bal = Double.parseDouble(txtStartingBalance.getText().trim());
	                                                            	        	                                                                                                
	                                                            	        	                                                                                                            if (id.isEmpty() || first.isEmpty() || last.isEmpty() ||
	                                                            	        	                                                                                                            		street.isEmpty() || city.isEmpty() || zip.isEmpty()) {
	                                                            	        	                                                                                                            	                lblStatus.setText("ERROR: All fields are required.");
	                                                            	        	                                                                                                            	                                return;
	                                                            	        	                                                                                                            }
	                                                            	        	                                                                                                            
	                                                            	        	                                                                                                                        Customer c = new Customer(id, first, last, street, city, state, zip);
	                                                            	        	                                                                                                                        
	                                                            	        	                                                                                                                                    Account a;
	                                                            	        	                                                                                                                                                if (rbChecking.isSelected()) {
	                                                            	        	                                                                                                                                                	                a = new CheckingAccount(c, id + "-C", bal);
	                                                            	        	                                                                                                                                                } else {
	                                                            	        	                                                                                                                                                	                a = new SavingsAccount(c, id + "-S", bal);
	                                                            	        	                                                                                                                                                }
	                                                            	        	                                                                                                                                                
	                                                            	        	                                                                                                                                                            bank.addCustomerWithAccount(c, a);
	                                                            	        	                                                                                                                                                                        lblStatus.setText("Customer and account added successfully.");
	                                                            	        	                                                                                                                                                                        
	                                                            	        } catch (Exception ex) {
	                                                            	        	            lblStatus.setText("ERROR: Invalid starting balance.");
	                                                            	        }
	                                                            }
	                                                            
	                                                                private void displayCustomer() {
	                                                                	        String id = txtCustomerId.getText().trim();
	                                                                	        
	                                                                	                Customer c = bank.getCustomer(id);
	                                                                	                        Account a = bank.getAccount(id);
	                                                                	                        
	                                                                	                                if (c == null || a == null) {
	                                                                	                                	            lblStatus.setText("ERROR: Customer not found.");
	                                                                	                                	                        return;
	                                                                	                                }
	                                                                	                                
	                                                                	                                        txtFirstName.setText(c.getFirstName());
	                                                                	                                                txtLastName.setText(c.getLastName());
	                                                                	                                                        txtStreet.setText(c.getStreet());
	                                                                	                                                                txtCity.setText(c.getCity());
	                                                                	                                                                        txtZip.setText(c.getZip());
	                                                                	                                                                                txtStartingBalance.setText("" + a.getBalance());
	                                                                	                                                                                        cboState.setSelectedItem(c.getState());
	                                                                	                                                                                        
	                                                                	                                                                                                if (a instanceof CheckingAccount) rbChecking.setSelected(true);
	                                                                	                                                                                                else rbSavings.setSelected(true);
	                                                                	                                                                                                
	                                                                	                                                                                                        lblStatus.setText("Record loaded. Balance: $" + a.getBalance());
	                                                                }
	                                                                
	                                                                    private void transaction() {
	                                                                    	        JTextField idField = new JTextField();
	                                                                    	                JTextField amountField = new JTextField();
	                                                                    	                
	                                                                    	                        JRadioButton dep = new JRadioButton("Deposit", true);
	                                                                    	                                JRadioButton wit = new JRadioButton("Withdraw");
	                                                                    	                                        ButtonGroup g = new ButtonGroup();
	                                                                    	                                                g.add(dep);
	                                                                    	                                                        g.add(wit);
	                                                                    	                                                        
	                                                                    	                                                                JPanel p = new JPanel(new GridLayout(3, 2));
	                                                                    	                                                                        p.add(new JLabel("Customer ID:")); p.add(idField);
	                                                                    	                                                                                p.add(new JLabel("Amount:")); p.add(amountField);
	                                                                    	                                                                                        p.add(dep); p.add(wit);
	                                                                    	                                                                                        
	                                                                    	                                                                                                int result = JOptionPane.showConfirmDialog(this, p, "Transaction",                
	                                                                    	                                                                                                		JOptionPane.OK_CANCEL_OPTION);
	                                                                    	                                                                                                
	                                                                    	                                                                                                        if (result != JOptionPane.OK_OPTION) return;
	                                                                    	                                                                                                        
	                                                                    	                                                                                                                String id = idField.getText().trim();
	                                                                    	                                                                                                                        double amount;
	                                                                    	                                                                                                                        
	                                                                    	                                                                                                                                try {
	                                                                    	                                                                                                                                	            amount = Double.parseDouble(amountField.getText().trim());
	                                                                    	                                                                                                                                } catch (Exception ex) {
	                                                                    	                                                                                                                                	            lblStatus.setText("ERROR: Invalid amount.");
	                                                                    	                                                                                                                                	                        return;
	                                                                    	                                                                                                                                }
	                                                                    	                                                                                                                                
	                                                                    	                                                                                                                                        Account a = bank.getAccount(id);
	                                                                    	                                                                                                                                                if (a == null) {
	                                                                    	                                                                                                                                                	            lblStatus.setText("ERROR: Customer not found.");
	                                                                    	                                                                                                                                                	                        return;
	                                                                    	                                                                                                                                                }
	                                                                    	                                                                                                                                                
	                                                                    	                                                                                                                                                        if (dep.isSelected()) {
	                                                                    	                                                                                                                                                        	            a.deposit(amount);
	                                                                    	                                                                                                                                                        	                        lblStatus.setText("Deposit successful. New balance: $" + a.getBalance());
	                                                                    	                                                                                                                                                        } else {
	                                                                    	                                                                                                                                                        	            boolean ok = a.withdraw(amount);
	                                                                    	                                                                                                                                                        	                        if (ok)
	                                                                    	                                                                                                                                                        	                        	                lblStatus.setText("Withdrawal successful. New balance: $" + a.getBalance());
	                                                                    	                                                                                                                                                        	                        else
	                                                                    	                                                                                                                                                        	                        	                lblStatus.setText("ERROR: Withdrawal not permitted.");
	                                                                    	                                                                                                                                                        }
	                                                                    }
	                                                                    
	                                                                        private void interest() {
	                                                                        	        String id = txtCustomerId.getText().trim();
	                                                                        	                Account a = bank.getAccount(id);
	                                                                        	                
	                                                                        	                        if (a == null) {
	                                                                        	                        	            lblStatus.setText("ERROR: Customer not found.");
	                                                                        	                        	                        return;
	                                                                        	                        }
	                                                                        	                        
	                                                                        	                                a.addInterest();
	                                                                        	                                        txtStartingBalance.setText("" + a.getBalance());
	                                                                        	                                        
	                                                                        	                                                lblStatus.setText("Interest added. New balance: $" + a.getBalance());
	                                                                        }
	                                                                        
	                                                                            private void clear() {
	                                                                            	        txtCustomerId.setText("");
	                                                                            	                txtFirstName.setText("");
	                                                                            	                	txtLastName.setText("");
	                                                                            	                        txtStreet.setText("");
	                                                                            	                                txtCity.setText("");
	                                                                            	                                        txtZip.setText("");
	                                                                            	                                                txtStartingBalance.setText("");
	                                                                            	                                                        cboState.setSelectedIndex(0);
	                                                                            	                                                                rbChecking.setSelected(true);
	                                                                            	                                                                        lblStatus.setText("Cleared.");
	                                                                            }
}