package dikki_dev.learn_spring_aspect_oriented_programming.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class HelloService {

    public String hello(String name){
        log.info("Call HelloService.hello()"); // Menambahkan log di awal setiap pemanggilan function tanpa AOP
        return "Hello " + name;
    }

    public String bye(String name){
        log.info("Call HelloService.bye()"); // Menambahkan log di awal setiap pemanggilan function tanpa AOP
        return "Bye " + name;
    }
}
