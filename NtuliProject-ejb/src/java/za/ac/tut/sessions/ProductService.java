package za.ac.tut.sessions;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entities.Product;

/**
 *
 * @author mondl
 */
@Local
public interface ProductService {
    public List<Product> getAllProduct();
    public Product findProduct(int productID);
    public void removeProduct(int productID);
}
