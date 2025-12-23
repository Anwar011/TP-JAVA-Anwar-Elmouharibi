package ma.formations.jms.consumer;

import ma.formations.jms.model.Article;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class TopicConsumer {

    @JmsListener(destination = "my_topic", containerFactory = "topicListenerFactory")
    public void receive1(Article article) {
        System.out.println("Subscriber 1 a reçu : " + article);
    }

    @JmsListener(destination = "my_topic", containerFactory = "topicListenerFactory")
    public void receive2(Article article) {
        System.out.println("Subscriber 2 a reçu : " + article);
    }
}
