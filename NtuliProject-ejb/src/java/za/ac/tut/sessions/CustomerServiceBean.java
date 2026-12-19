package za.ac.tut.sessions;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import za.ac.tut.entities.Customer;

/**
 *
 * @author mondl
 */
@Stateless
public class CustomerServiceBean implements CustomerService{
    
    @PersistenceContext(unitName = "NtuliProject-ejbPU")
    EntityManager manager;

    @Override
    public void storeCustomer(Customer customer) {
        manager.persist(customer);
    }

    @Override
    public Customer validateLogon(String email, String password) {
        Query query = manager.createQuery("SELECT c FROM Customer c WHERE c.email = :email AND c.password = :password");
        query.setParameter("email", email);
        query.setParameter("password", password);
        
        Customer customer;
        try{
            customer = (Customer) query.getSingleResult();
        
        }catch (Exception e){
            customer = null;
        }
        return customer;        
    }
    
}
