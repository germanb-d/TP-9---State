package ejercicios.dos;

public class EstadoError implements Estado {

    @Override
    public void valor(Calculadora calculadora, double valor) {
    }

    @Override
    public void mas(Calculadora calculadora) {
    }

    @Override
    public void menos(Calculadora calculadora) {
    }

    @Override
    public void por(Calculadora calculadora) {
    }

    @Override
    public void dividido(Calculadora calculadora) {
    }

    @Override
    public String mostrar(Calculadora calculadora) {
        return Calculadora.MSG_ESTADO_ERROR;
    }

    @Override
    public String nombre() {
        return "Error";
    }

    @Override
    public void borrar(Calculadora calculadora) {
        calculadora.reset();
    }
}