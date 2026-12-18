package mihir.prabhakar.crudOperationDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class CrudOperationDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudOperationDemoApplication.class, args);
		System.out.println("project running successfully ahahahi");
	}

}
