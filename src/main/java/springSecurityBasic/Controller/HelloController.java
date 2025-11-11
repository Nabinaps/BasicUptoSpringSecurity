package springSecurityBasic.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a PUBLIC endpoint, no login needed!";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "Welcome USER!";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Welcome ADMIN!";
    }
}
