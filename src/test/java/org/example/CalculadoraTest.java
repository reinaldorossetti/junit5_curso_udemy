package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes da Classe Calculadora")
class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Nested
    @DisplayName("Testes de Soma")
    class SomaTests {

        @Test
        @DisplayName("Deve somar dois números positivos corretamente")
        void deveSomarDoisNumerosPositivos() {
            int resultado = calculadora.somar(5, 3);
            assertEquals(8, resultado, "5 + 3 deve ser 8");
        }

        @Test
        @DisplayName("Deve somar números negativos corretamente")
        void deveSomarNumerosNegativos() {
            assertEquals(-5, calculadora.somar(-2, -3));
        }
    }

    @Nested
    @DisplayName("Testes de Subtração")
    class SubtracaoTests {

        @Test
        @DisplayName("Deve subtrair dois números corretamente")
        void deveSubtrairDoisNumeros() {
            assertEquals(2, calculadora.subtrair(5, 3));
        }
    }

    @Nested
    @DisplayName("Testes de Multiplicação")
    class MultiplicacaoTests {

        @Test
        @DisplayName("Deve multiplicar dois números inteiros")
        void deveMultiplicarCorretamente() {
            assertEquals(20, calculadora.multiplicar(4, 5));
        }

        @Test
        @DisplayName("Multiplicação por zero deve retornar zero")
        void deveRetornarZeroAoMultiplicarPorZero() {
            assertEquals(0, calculadora.multiplicar(10, 0));
        }
    }

    @Nested
    @DisplayName("Testes de Divisão")
    class DivisaoTests {

        @Test
        @DisplayName("Deve dividir dois números inteiros retornando double")
        void deveDividirCorretamente() {
            assertEquals(2.5, calculadora.dividir(5, 2));
        }

        @Test
        @DisplayName("Deve lançar exceção ao dividir por zero")
        void deveLancarExcecaoDivisaoPorZero() {
            ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
                calculadora.dividir(10, 0);
            });
            assertEquals("Não é possível dividir por zero", exception.getMessage());
        }
    }
}