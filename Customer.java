package courseProject;

public class Customer {
	
	    private String customerId;
	        private String firstName;
	            private String lastName;
	                private String street;
	                    private String city;
	                        private String state;
	                            private String zip;
	                            
	                                public Customer(String customerId, String firstName, String lastName,                    
	                                		String street, String city, String state, String zip) {
	                                	        this.customerId = customerId;
	                                	                this.firstName = firstName;
	                                	                        this.lastName = lastName;
	                                	                                this.street = street;
	                                	                                        this.city = city;
	                                	                                                this.state = state;
	                                	                                                        this.zip = zip;
	                                }
	                                
	                                    public String getCustomerId() {
	                                    	        return customerId;
	                                    }
	                                    
	                                        public String getFirstName() {
	                                        	        return firstName;
	                                        }
	                                        
	                                            public String getLastName() {
	                                            	        return lastName;
	                                            }
	                                            
	                                                public String getStreet() {
	                                                	        return street;
	                                                }
	                                                
	                                                    public String getCity() {
	                                                    	        return city;
	                                                    }
	                                                    
	                                                        public String getState() {
	                                                        	        return state;
	                                                        }
	                                                        
	                                                            public String getZip() {
	                                                            	        return zip;
	                                                            }
	                                                            
	                                                                public String toString() {
	                                                                	        return firstName + " " + lastName + ", " + street + ", " + city + ", " + state + " " + zip;
	                                                                }
}