import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.XMLFormatter;
/** This Logger Customer.
 * @author Robert Firor
 * @version 1.0
 */
public class LoggerCustomer {
	//create fileHandler
	private static FileHandler fileHandler;
	//create the logger using the name of the class
	private static Logger Customers = Logger.getLogger(LoggerCustomer.class.getName());
	//define the main that throws an IOException
	/**
	 * Abstract - This is the main method which is the point of entry Java
	 * @param args - Command line arguments (not used)
	 * @throws IOException - Input Output Exception 
	 */
	public static void main(String[] args) throws IOException {
		
		
		fileHandler = new FileHandler(LoggerCustomer.class.getName() + ".log");

		// set XML format
		fileHandler.setFormatter(new XMLFormatter());
		Customers.setLevel(Level.ALL);
		Customers.addHandler(fileHandler);

		
		for (java.util.logging.Handler h : java.util.logging.Logger.getLogger("").getHandlers()) {
			h.setLevel(Level.ALL);
		}

		
		
		
		
		//log info messages
		Customers.info("Log message redirected to a file");
		Customers.info("The name of the logger is " + Customers.getName() + 
    		  " \nwhich is same as class name: "
                + LoggerCustomer.class.getName());
		//log a severe message
		Customers.log(Level.SEVERE, "My severe log");
		//log a Warning message
		Customers.log(Level.WARNING, "My warning log");
		//log a Info message
		Customers.log(Level.INFO, "My info log");
		//log a All message
		Customers.log(Level.ALL, "My all log");
		//log a Fine message
		Customers.log(Level.FINE, "My fine log");
		
}
}

