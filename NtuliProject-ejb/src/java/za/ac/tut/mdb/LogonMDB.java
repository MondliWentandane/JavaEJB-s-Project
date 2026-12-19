package za.ac.tut.mdb;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Resource;
import javax.ejb.ActivationConfigProperty;
import javax.ejb.EJB;
import javax.ejb.MessageDriven;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;
import za.ac.tut.sessions.CustomerService;
/**
 *
 * @author mondl
 */
@MessageDriven(activationConfig = {
    @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/logonQueue"),
    @ActivationConfigProperty(propertyName = "subscriptionDurability", propertyValue = "Durable"),
    @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "javax.jms.Queue")
})
public class LogonMDB implements MessageListener {
    
    @Resource(mappedName = "jms/NtuliConnectionFactory")
    ConnectionFactory factory;
    @EJB
    CustomerService service;
    
    @Override
    public void onMessage(Message message) {
        
        if(message instanceof TextMessage){
            try {
                Connection connection = null;
                TextMessage msg = (TextMessage) message;
                String text = msg.getText();
                
                
                
            } catch (JMSException ex) {
               
            }
        }
        
        
    }
    
}
