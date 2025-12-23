package ma.formations.jms.config;

import jakarta.jms.ConnectionFactory;
import org.apache.activemq.artemis.jms.client.ActiveMQConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;

@Configuration
public class JmsConfig {

    @Bean
    public ConnectionFactory connectionFactory() {
        return new ActiveMQConnectionFactory(
                "tcp://localhost:61616",
                "admin",
                "admin"
        );
    }

    @Bean(name = "topicListenerFactory")   // 👈 OBLIGATOIRE !
    public DefaultJmsListenerContainerFactory topicListenerFactory(ConnectionFactory cf) {

        DefaultJmsListenerContainerFactory factory =
                new DefaultJmsListenerContainerFactory();

        factory.setConnectionFactory(cf);
        factory.setPubSubDomain(true);    // mode TOPIC

        return factory;
    }
}
