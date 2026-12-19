/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.sessions;

import javax.ejb.Local;
import za.ac.tut.entities.Customer;

/**
 *
 * @author mondl
 */
@Local
public interface CustomerService {
    public void storeCustomer(Customer customer);
    public Customer validateLogon(String email, String password);
}
