package ma.formations.jms;

import ma.formations.jms.model.Article;
import ma.formations.jms.producer.TopicProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jms.annotation.EnableJms;

@SpringBootApplication
@EnableJms
public class JmsActivemqExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(JmsActivemqExampleApplication.class, args);
    }

    @Bean
    CommandLineRunner test(TopicProducer producer) {
        return args -> {

            producer.send(new Article(1L, "ARTICLE_1", 1522.0));
            producer.send(new Article(2L, "ARTICLE_2", 2100.0));
            producer.send(new Article(3L, "ARTICLE_3", 15000.0));
            producer.send(new Article(4L, "ARTICLE_4", 900.0));
        };
    }
}
