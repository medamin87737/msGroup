package tn.esprit.spring.msuser4twin6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "tn.esprit.spring.msuser4twin6.feign")
public class MSUser4twin6Application {

    public static void main(String[] args) {
        SpringApplication.run(MSUser4twin6Application.class, args);
    }
}
