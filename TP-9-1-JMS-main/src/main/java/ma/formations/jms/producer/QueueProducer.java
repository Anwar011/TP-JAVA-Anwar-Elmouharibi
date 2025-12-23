package ma.formations.jms.producer;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class QueueProducer {

    @Autowired
    private JmsTemplate jmsTemplate;

    public void send(String message) {
        jmsTemplate.send("queue1", session -> {
            TextMessage textMessage = session.createTextMessage(message);
            return textMessage;
        });
        System.out.println("Message envoyé : " + message);
    }
}
