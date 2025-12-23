package ma.formations.jms.consumer;

import jakarta.jms.Message;
import jakarta.jms.TextMessage;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class QueueConsumer {

    @JmsListener(destination = "queue1")
    public void receive(Message message) throws Exception {
        if (message instanceof TextMessage textMessage) {
            System.out.println("Message reçu : " + textMessage.getText());
        }
    }
}
