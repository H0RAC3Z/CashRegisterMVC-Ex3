import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CashRegisterModel {

	private PropertyChangeSupport observables;
	private ArrayList<Product> myProducts;
	
	CashRegisterModel (ArrayList<Product> products) {
		myProducts=products;
		observables = new PropertyChangeSupport(this);
	}

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
		// TODO Auto-generated constructor stub - complete
		this.observables.addPropertyChangeListener(pcl);
    }
    
   
    public void processUPC(int code) {
    	// use UPC to look up product and price - complete
    	BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("./src/file.txt")); // file path goes here
            String line;
            while ((line = reader.readLine()) != null) {
                String[] lineArr = line.split(" ");
                    if(code == Integer.parseInt(lineArr[0].replaceAll("\\s", ""))) {// take white space out just in case, and compare upc
                        this.myProducts.add(new Product(code, lineArr[1], Double.parseDouble(lineArr[2].trim())));
						break;
					}
            }
        } catch (IOException e) { // catches error reading file
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        } finally { // after finishing in all cases, close the buffered reader
            try {
                if (reader != null) {
                    reader.close();
                }
            } catch (IOException e) { // if cannot close buffered reader
                System.out.println("Error closing the reader.");
                e.printStackTrace();
            }
        }
    	// Notify observers - complete 
		this.observables.firePropertyChange("product", null, this.myProducts.get(this.myProducts.size() - 1));
    }
	

	public ArrayList<Product>	getProductList() {
		return this.myProducts;
	}
	
}
