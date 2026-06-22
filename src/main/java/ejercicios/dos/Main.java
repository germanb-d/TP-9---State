package ejercicios.dos;

public class Main {
    static void main() {
        Calculadora calculadora = new Calculadora();

        System.out.println("Estado inicial: " + calculadora.getEstado().nombre());

        calculadora.valor(10);

        System.out.println("Estado después de ingresar operando: " + calculadora.getEstado().nombre());

        calculadora.mas();
        System.out.println("Estado: " + calculadora.getEstado().nombre());

        calculadora.mas();
        System.out.println("Estado: " + calculadora.getEstado().nombre());

        calculadora.borrar();

        System.out.println("Estado después de ingresar operando cero: " + calculadora.getEstado().nombre());

        calculadora.valor(10);

        calculadora.mostrar();
    }
}
