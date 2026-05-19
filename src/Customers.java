/** Purpose: Customers class 
* @author Robert Firor
* @since 4/22/2026
* @version 1.0
*/ 
public class Customers {
	private String name;
    private String type;
    private String address;
    private String city;
    private String state;
    private String zipcode;
    
    /**
     * Abstract - Constructor 
     * @param name - Name 
     * @param type - Type 
     * @param address - Address 
     * @param city - City 
     * @param state - State 
     * @param zipcode - Zipecode 
     */
    public Customers(String name, String type, String address, String city, String state, String zipcode) {
		super();
		this.name = name;
		this.type = type;
		this.address = address;
		this.city = city;
		this.state = state;
		this.zipcode = zipcode;
	}
    /**
     * Abstract - Get Name 
     * @return name
     */
	public String getName() {
		return name;
	}
	/**
	 * Abstract - Set Name
	 * @param name - Name
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * Abstract - Get Type
	 * @return type
	 */
	public String getType() {
		return type;
	}
	/**
	 * Abstract - Set Type
	 * @param type - Type
	 */
	public void setType(String type) {
		this.type = type;
	}
	/**
	 * Abstract - Get Address
	 * @return address
	 */
	public String getAddress() {
		return address;
	}
	/**
	 * Abstract - Set Address 
	 * @param address - Address
	 */
	public void setAddress(String address) {
		this.address = address;
	}
	/**
	 * Abstract - Get City 
	 * @return city
	 */
	public String getCity() {
		return city;
	}
	/**
	 * Abstract - Set City 
	 * @param city - City 
	 */
	public void setCity(String city) {
		this.city = city;
	}
	/**
	 * Abstract - Get State 
	 * @return state
	 */
	public String getState() {
		return state;
	}
	/**
	 * Abstract - Set State
	 * @param state - State
	 */
	public void setState(String state) {
		this.state = state;
	}
	/**
	 * Abstract - Get Zipcode 
	 * @return zipcode
	 */
	public String getZipCode() {
		return zipcode;
	}
	/**
	 * Abstract Set ZipCode 
	 * @param zipCode - ZipCode
	 */
	public void setZipCode(String zipCode) {
		this.zipcode = zipCode;
	}
		/**
		 * Abstract - To String 
		 * @return "ViewCustomers:: Name=" + this.name + " Type=" + this.type + " Address=" + this.address +
	                " City=" + this.city + " State=" + this.state + " Zipcode=" + this.zipcode;
		 */
	  @Override
	    public String toString() {
	        return "ViewCustomers:: Name=" + this.name + " Type=" + this.type + " Address=" + this.address +
	                " City=" + this.city + " State=" + this.state + " Zipcode=" + this.zipcode;
	    }
}
