package za.ac.tut.sessions;

import java.util.ArrayList;
import javax.ejb.Local;
import za.ac.tut.entities.Product;

/**
 *
 * @author mondl
 */
@Local
public interface ShoppingCartService {
    public void initialiseCart();
    public void addCart(Product product);
    public void removeProduct(int productID);
    public ArrayList<Product> getAllItems();    
}
