package ma.formations.jms.producer;

import jakarta.jms.JMSException;
import jakarta.jms.ObjectMessage;
import jakarta.jms.Topic;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import ma.formations.jms.model.Article;

@Component
public class TopicProducer {

    private final JmsTemplate jmsTemplate;

    public TopicProducer(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
        this.jmsTemplate.setPubSubDomain(true); // TOPIC MODE
    }

    public void send(Article article) {
        jmsTemplate.convertAndSend("my_topic", article);
        System.out.println("Message envoyé TOPIC : " + article);
    }
}
