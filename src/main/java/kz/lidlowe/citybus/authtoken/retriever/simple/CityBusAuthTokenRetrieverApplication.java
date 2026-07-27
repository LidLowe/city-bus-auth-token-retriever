package kz.lidlowe.citybus.authtoken.retriever.simple;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CityBusAuthTokenRetrieverApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityBusAuthTokenRetrieverApplication.class, args);
    }

}
