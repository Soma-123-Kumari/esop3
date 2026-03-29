package org.jsp.esop3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(scanBasePackages = {"com.jsp.allocationService","org.jsp.esop3"},
excludeName = "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration")

public class Esop3Application {

    public static void main(String[] args) {
        SpringApplication.run(Esop3Application.class, args);
    }

}
