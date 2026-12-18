package mihir.prabhakar.crudOperationDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserService {
    @GetMapping("/api/hello")
    public String hello(){
        return "<h1>working fine </h1>";
    }

}
