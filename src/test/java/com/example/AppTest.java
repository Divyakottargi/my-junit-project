package com.example;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    App app = new App();

    @Test
    public void testAdd() {
        assertEquals(5, app.add(2, 3));
    }
}