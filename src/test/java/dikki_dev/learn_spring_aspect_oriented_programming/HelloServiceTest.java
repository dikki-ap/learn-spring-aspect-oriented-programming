package dikki_dev.learn_spring_aspect_oriented_programming;

import dikki_dev.learn_spring_aspect_oriented_programming.service.HelloService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class HelloServiceTest {

    @Autowired
    private HelloService helloService;

    @Test
    void testHelloService(){
        Assertions.assertEquals("Hello Dikki", helloService.hello("Dikki"));
        Assertions.assertEquals("Bye Dikki", helloService.bye("Dikki"));
    }
}
