package za.ac.tut.sessions;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import za.ac.tut.entities.Product;

/**
 *
 * @author mondl
 */
@Stateless
public class ProductServiceBean implements ProductService{
    
    @PersistenceContext(name = "NtuliProject-ejbPU")
    EntityManager manager;

    @Override
    public List<Product> getAllProduct() {
        Query query = manager.createQuery("SELECT p FROM Product p");
        List<Product> theList = query.getResultList();
        
        return theList;
    }

    @Override
    public Product findProduct(int productID) {
        Product theProduct = manager.find(Product.class, productID);
        if(theProduct == null){
            return null;
        }
        return theProduct;
    }

    @Override
    public void removeProduct(int productID) {
        Product theProduct = findProduct(productID);
        if(theProduct != null){
            manager.remove(theProduct);
        }
    }    
}
