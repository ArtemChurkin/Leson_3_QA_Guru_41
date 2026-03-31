package tests.examples;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JUnitExampleTests {

    @BeforeEach
    void startBrowser(){
        System.out.println("Browser has started");
    }

    @AfterEach
    void stopBrowser() {
        System.out.println("Browser has stopped");
    }

    @Test
    void firstTest(){
        System.out.println("- FirstTest");
    }

    @Test
    void secondTest(){
        System.out.println("- SecondTest");
    }
}
