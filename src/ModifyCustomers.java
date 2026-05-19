import java.io.File;
import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
/** Purpose: Modify Students XML 
* @author Robert Firor
* @since 4/11/2026
* @version 1.0
*/ 
public class ModifyCustomers {
	/**
	 * Abstract - This is the main method which is the point of entry Java
	 * @param args - Command line arguments (not used)
	 * @throws XPathExpressionException - XPathExpressionException
	 */
    public static void main(String[] args) throws XPathExpressionException {
    	//define your input file
        String filePath = "Customers.xml";
        File xmlFile = new File(filePath);
        //create the instance of the document builder factory
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;
        //start a try-catch block
        try {
        	//create a new Document Builder
            dBuilder = dbFactory.newDocumentBuilder();
            //parse the xml and get the document elements
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();
            
            
          //Remove whitespace only text nodes.
            
            XPath xp = XPathFactory.newInstance().newXPath();
            NodeList nl = (NodeList) xp.evaluate("//text()[normalize-space()='']", doc, XPathConstants.NODESET);

            for (int i = 0; i < nl.getLength(); i++) {
            Node n = nl.item(i);
            n.getParentNode().removeChild(n);
            }
            
            
            
            
       
            
            //add new element
            addElement(doc);
            
          //add new element
            addElement2(doc);
            
          //add new element
            addElement3(doc);
            
            
            //write the updated document to file or console
            doc.getDocumentElement().normalize();
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("Customers_updated.xml"));
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.transform(source, result);
            System.out.println("XML file updated successfully");
            
        } catch (SAXException | ParserConfigurationException | IOException | TransformerException e1) {
            e1.printStackTrace();
        }
    }
    /**
     * Abstract - Add Element 
     * @param doc - document elements 
     */
    private static void addElement(Document doc) {
        NodeList customers = doc.getElementsByTagName("Customer");

        String[] phoneNumbers = {
            "513-555-1234",
            "513-555-5678",
            "513-555-9012",
            "513-555-3456",
            "513-555-3476"
        };

        for (int i = 0; i < customers.getLength(); i++) {
            Element cust = (Element) customers.item(i);

            if (cust.getElementsByTagName("phone").getLength() == 0) {

                String phoneNumber = phoneNumbers[i % phoneNumbers.length];

                Element phoneElement = doc.createElement("phone");
                phoneElement.appendChild(doc.createTextNode(phoneNumber));

                cust.appendChild(phoneElement);
            }
        }
    }
    
    
    /**
     * Abstract - Add Element 
     * @param doc - document elements 
     */
    private static void addElement2(Document doc) {
        NodeList customers = doc.getElementsByTagName("Customer");

        String[] ContactName = {
            "Jill Smith",
            "Adam West",
            "Bill Evens",
            "Andrew Steel",
            "Billy Zane"
        };

        for (int i = 0; i < customers.getLength(); i++) {
            Element cust = (Element) customers.item(i);

            if (cust.getElementsByTagName("ContactName").getLength() == 0) {

                String ContactNames = ContactName[i % ContactName.length];

                Element phoneElement = doc.createElement("ContactName");
                phoneElement.appendChild(doc.createTextNode(ContactNames));

                cust.appendChild(phoneElement);
            }
        }
    }
    
    
    /**
     * Abstract - Add Element 
     * @param doc - document elements 
     */
    private static void addElement3(Document doc) {
        NodeList customers = doc.getElementsByTagName("Customer");

        String[] EmailAddress = {
            "JillSmith@gmail.com",
            "AdamWest@gmail.com",
            "BillEvens@gmail.com",
            "AndrewSteel@gmail.com",
            "BillyZane@gmail.com"
        };

        for (int i = 0; i < customers.getLength(); i++) {
            Element cust = (Element) customers.item(i);

            if (cust.getElementsByTagName("EmailAddress").getLength() == 0) {

                String EmailAddresses = EmailAddress[i % EmailAddress.length];

                Element phoneElement = doc.createElement("EmailAddress");
                phoneElement.appendChild(doc.createTextNode(EmailAddresses));

                cust.appendChild(phoneElement);
            }
        }
    }
}
    
    
 
            
            

    
    
    
    
    
   
   