package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCalculator {

    Calculator calc;

    @BeforeAll
    static void beforeAll() {
        System.out.println("before all");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("after all");
    }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("after each");
    }

    @Test
    @Order(1)
    @DisplayName("test add")
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(0, calc.add(-1, 1));
    }

    @Test
    @Order(2)
    @DisplayName("test divide by zero")
    void testDivide() {
        assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
    }

    @Test
    @Order(3)
    @Timeout(1)
    @DisplayName("timeout test")
    void testTimeout() {
        calc.add(1, 1);
    }

    @Test
    @Disabled("fix later")
    void failingTest() {
        assertEquals(10, calc.add(2, 3));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4})
    @DisplayName("parameterized test for positive numbers")
    void testPositiveNumbers(int num) {
        assertTrue(num > 0);
    }
}