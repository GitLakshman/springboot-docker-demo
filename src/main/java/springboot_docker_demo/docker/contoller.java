package springboot_docker_demo.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class contoller {
    @GetMapping("/")
    public String hello() {
        return "Spring Boot Docker App Running!";
    }
}
