import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/** Purpose: Get User Input
* @author Robert Firor
* @since 4/22/2026
* @version 1.1
*/ 
public class GetUserInput {

    private static final BufferedReader reader =
        new BufferedReader(new InputStreamReader(System.in));
	/**
	 * Abstract - This is the main method which is the point of entry Java
	 * @param args - Command line arguments (not used)
	 */
    public static void main(String[] args) {

        try {
            int intResponse = 0;

            do {
                System.out.print("1-View Customers and 2-Create Modified Customers File");
                intResponse = readIntegerFromUser();
            } while (intResponse < 1 || intResponse > 2);

            if (intResponse == 1) {
            	ViewCustomers.main(args);
            	
                System.out.printf("%nRoot element is : Customers%n");

                Customers[] customers = {
                    new Customers("ACME Hauling", "commercial", "123 Main Street", "Cincinnati", "OH", "45211"),
                    new Customers("AJ Newtown", "residential", "1 Sunny Way", "Cincinnati", "OH", "45010"),
                    new Customers("Foster Burgers", "commercial", "2000 Chester Road", "Cincinnati", "OH", "45242"),
                    new Customers("BSI", "commercial", "1000 Business Way", "Cincinnati", "OH", "45241"),
                    new Customers("THX", "commercial", "23 Main Street", "Cincinnati", "OH", "45211")
                };

                for (int i = 0; i < customers.length; i++) {
                    printCustomer(i + 1, customers[i]);
                }

            } else if (intResponse == 2) {
                ModifyCustomers.main(args);   // consider refactoring later
                LoggerCustomer.main(args);    // consider refactoring later
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    /**
     * Abstract - Print Customer 
     * @param id - ID
     * @param customer - Customer 
     */
    public static void printCustomer(int id, Customers customer) {
        System.out.printf("%nCustomer ID %d%n", id);
        System.out.printf("%-8s %s%n", "Name:", customer.getName());
        System.out.printf("%-8s %s%n", "Type:", customer.getType());
        System.out.printf("%-8s %s%n", "Address:", customer.getAddress());
        System.out.printf("%-8s %s, %s %s%n", "", customer.getCity(), customer.getState(), customer.getZipCode());
    }
    /**
     * Abstract - Read Integer From User 
     * @return - Integer.parseInt(input)
     */
    public static int readIntegerFromUser() {
        while (true) {
            try {
                String input = reader.readLine();

                if (input == null) {
                    throw new IOException("Input stream closed.");
                }

                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            } catch (IOException e) {
                System.out.println("Input error: " + e.getMessage());
                return -1;
            }
        }
    }
}