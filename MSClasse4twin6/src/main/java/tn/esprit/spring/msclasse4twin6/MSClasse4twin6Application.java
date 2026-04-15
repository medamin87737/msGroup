package tn.esprit.spring.msclasse4twin6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@EnableRabbit
public class MSClasse4twin6Application {

    public static void main(String[] args) {
        SpringApplication.run(MSClasse4twin6Application.class, args);
    }
}
