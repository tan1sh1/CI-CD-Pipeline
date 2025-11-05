package com.example.demo;

import com.example.demo.controller.HelloController;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloControllerTest {

    @Test
    void testHelloMessage() {
        HelloController controller = new HelloController();
        assertEquals("Hello from CI/CD Pipeline!", controller.hello());
    }
}
