package tn.eprit.bahabouaicha4cce2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling; // 👈 Zid hedha

@EnableScheduling
@SpringBootApplication
public class BahaBouaicha4cce2Application {

    public static void main(String[] args) {
        SpringApplication.run(BahaBouaicha4cce2Application.class, args);
    }

}