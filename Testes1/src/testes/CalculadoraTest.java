package testes;
import model.Calculadora;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    private final Calculadora calc = new Calculadora();

    @Test
    @DisplayName("Testa a soma")
    void testSomar() {
        assertEquals(5, calc.somar(2, 3));
    }

    @Test
    @DisplayName("Testa a subtração")
    void testSubtrair() {
        assertEquals(0, calc.subtrair(1, 1));
    }

    @Test
    @DisplayName("Testa a multiplicação")
    void testMultiplicar() {
        assertEquals(25, calc.multiplicar(5, 5));
    }

    @Test
    @DisplayName("Testa a divisão")
    void testDividir() {
        assertEquals(4, calc.dividir(8, 2));
    }

    @Test
    @DisplayName("Testa divisão por zero")
    void testDividirPorZero(){
        Exception exception = assertThrows(IllegalArgumentException.class, () -> { calc.dividir(5, 0);
        });
        assertEquals("Divisão por zero", exception.getMessage());
    }

    @Test
    @DisplayName("Testa exponencial")
    void testExponencial(){
        assertEquals(8, calc.exponencial(2, 3));
    }
}