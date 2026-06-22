package ejercicios.dos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculadoraTest {

    @Test
    void sumaCorrectamente() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.mas();
        c.valor(5);

        assertEquals("15.0", c.mostrar());
        assertEquals("Inicial", c.getEstado().nombre());
    }

    @Test
    void restaCorrectamente() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.menos();
        c.valor(3);

        assertEquals("7.0", c.mostrar());
    }

    @Test
    void multiplicaCorrectamente() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.por();
        c.valor(3);

        assertEquals("30.0", c.mostrar());
    }

    @Test
    void divideCorrectamente() {
        Calculadora c = new Calculadora();

        c.valor(20);
        c.dividido();
        c.valor(4);

        assertEquals("5.0", c.mostrar());
    }

    @Test
    void mostrarMientrasEsperaOperandoProvocaError() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.mas();

        assertEquals(Calculadora.MSG_ESTADO_ERROR, c.mostrar());

        assertEquals("Error", c.getEstado().nombre());
    }

    @Test
    void dosOperacionesSeguidasProvocanError() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.mas();
        c.menos();

        assertEquals("Error", c.getEstado().nombre());
        assertEquals(Calculadora.MSG_ESTADO_ERROR, c.mostrar());
    }

    @Test
    void divisionPorCeroProvocaError() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.dividido();
        c.valor(0);

        assertEquals("Error", c.getEstado().nombre());

        assertEquals(Calculadora.MSG_ESTADO_ERROR, c.mostrar());
    }

    @Test
    void borrarRecuperaDesdeError() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.mas();
        c.menos(); // ERROR

        assertEquals("Error", c.getEstado().nombre());

        c.borrar();

        assertEquals("Inicial", c.getEstado().nombre());
        assertEquals("0.0", c.mostrar());
    }

    @Test
    void cualquierOperacionEnEstadoErrorMantieneError() {
        Calculadora c = new Calculadora();

        c.valor(10);
        c.mas();
        c.menos(); // ERROR

        c.mas();
        c.por();
        c.dividido();
        c.valor(100);

        assertEquals("Error", c.getEstado().nombre());

        assertEquals(Calculadora.MSG_ESTADO_ERROR, c.mostrar());
    }
}