package ejercicios.dos;

public interface Estado {

    void valor(Calculadora calculadora, double valor);

    void mas(Calculadora calculadora);

    void menos(Calculadora calculadora);

    void por(Calculadora calculadora);

    void dividido(Calculadora calculadora);

    String mostrar(Calculadora calculadora);

    String nombre();

    void borrar(Calculadora calculadora);
}