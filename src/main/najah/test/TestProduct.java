package main.najah.test;

import main.najah.code.Product;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
public class TestProduct {

    Product product;

    @BeforeEach
    void setup() {
        product = new Product("phone", 100);
    }

    @Test
    @DisplayName("valid product price")
    void testPrice() {
        assertEquals(100, product.getPrice());
    }

    @Test
    @DisplayName("invalid product price")
    void testInvalidPrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("phone", -10);
        });
    }
}