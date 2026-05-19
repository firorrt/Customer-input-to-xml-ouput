import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/** Purpose: Create Customer XML 
* @author Robert Firor
* @since 4/17/2026
* @version 1.0
*/ 
public class ViewCustomers {

		/**
		 * Abstract - This is the main method which is the point of entry Java
		 * @param args - Command line arguments (not used)
		 */
	    public static void main(String[] args) {
	        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
	        DocumentBuilder dBuilder;
	        try {
	        	//create an instance of the DocumentBuilder
	            dBuilder = dbFactory.newDocumentBuilder();
	            //create new instance of a DOM Document object to build a DOM tree with
	            Document doc = dBuilder.newDocument();
	            //add elements to Document
	            Element rootElement =
	                doc.createElementNS("https://www.w3.org/1999/xhtml", "Customers");
	            //append root element to document
	            doc.appendChild(rootElement);

	            //append first child element to root element
	            rootElement.appendChild(getCustomer(doc, "1", "ACME Hauling", "commercial", "123 Main Street", "Cincinnati", "OH", "45211"));

	            //append second child
	            rootElement.appendChild(getCustomer(doc, "2", "AJ Newtown", "residential", "1 Sunny Way", "Cincinnati", "OH", "45010"));

	            //append third child
	            rootElement.appendChild(getCustomer(doc, "3", "Foster Burgers", "commercial", "2000 Chester Road", "Cincinnati", "OH", "45242"));
	            
	          //append third child
	            rootElement.appendChild(getCustomer(doc, "4", "BSI", "commercial", "1000 Business Way", "Cincinnati", "OH", "45241"));
	            
	          //append third child
	            rootElement.appendChild(getCustomer(doc, "5", "THX", "commercial", "23 Main Street", "Cincinnati", "OH", "45211"));
	            
	            //for output to file, console
	            TransformerFactory transformerFactory = TransformerFactory.newInstance();
	            Transformer transformer = transformerFactory.newTransformer();
	            //for indenting and printing line by line
	            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
	            
	            DOMSource source = new DOMSource(doc);

	            //write to console or file
	            StreamResult console = new StreamResult(System.out);
	            StreamResult file = new StreamResult(new File("Customers.xml"));

	            //write data
	            transformer.transform(source, console);
	            transformer.transform(source, file);
	            //System.out.println("DONE");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    /**
	     * Abstract - Get Employee 
	     * @param doc - Doc 
	     * @param id - ID
	     * @param name - Name 
	     * @param age - Age 
	     * @param major - Major 
	     * @param gender - Gender 
	     * @param string2 
	     * @param string 
	     * @return Student 
	     */
	    private static Node getCustomer(Document doc, String id, String name, String type, String address,
	            String city, String state, String zipecode) {
	        Element Customer = doc.createElement("Customer");

	        //set id attribute
	        Customer.setAttribute("id", id);

	        //create name element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "name", name));

	        //create age element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "type", type));

	        //create role element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "major", address));

	        //create gender element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "city", city));
	        
	      //create gender element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "state", state));
	        
	      //create gender element
	        Customer.appendChild(getEmployeeElements(doc, Customer, "zipecode", zipecode));

	        return Customer;
	    }


	    //utility method to create text node
	    /**
	     * Abstract - Get Employee Elements 
	     * @param doc - Doc 
	     * @param element - Element 
	     * @param name - Name 
	     * @param value - Value 
	     * @return node 
	     */
	    private static Node getEmployeeElements(Document doc, Element element, String name, String value) {
	        Element node = doc.createElement(name);
	        node.appendChild(doc.createTextNode(value));
	        return node;
	    }

	}
