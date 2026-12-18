package mihir.prabhakar.crudOperationDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
// @SpringBootApplication(exclude = {DataSourceAutoConfiguration.class}) -> we write this because of @EnableAutoConfigurationas spring boot automatically configure the jpa dependency so we need to make it excluded
public class CrudOperationDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudOperationDemoApplication.class, args);
		System.out.println("project running successfully ahahahi");
	}

}
