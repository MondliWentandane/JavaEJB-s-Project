package za.ac.tut.sessions;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.Stateful;
import za.ac.tut.entities.Product;

/**
 *
 * @author mondl
 */
@Stateful
public class ShoppingCartServiceBean implements ShoppingCartService{
    
    private ArrayList<Product> shoppingCart;
    
    @PostConstruct
    @Override
    public void initialiseCart() {
        shoppingCart = new ArrayList<>();
    }

    @Override
    public void addCart(Product product) {
        shoppingCart.add(product);
    }

    @Override
    public void removeProduct(int productID) {
        for (Product product : shoppingCart) {
            if(product.getProductID() == productID){
                shoppingCart.remove(product);
                break;
            }
        }
    }

    @Override
    public ArrayList<Product> getAllItems() {
        return shoppingCart;
    }
    
}
