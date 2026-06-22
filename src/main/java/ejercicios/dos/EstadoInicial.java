package ejercicios.dos;

public class EstadoInicial implements Estado {

    @Override
    public void valor(Calculadora calculadora, double valor) {
        calculadora.setValorAcumulado(valor);
    }

    @Override
    public void mas(Calculadora calculadora) {
        calculadora.setOperacion(Operacion.SUMA);
        calculadora.setEstado(new EstadoEsperandoOperando());
    }

    @Override
    public void menos(Calculadora calculadora) {
        calculadora.setOperacion(Operacion.RESTA);
        calculadora.setEstado(new EstadoEsperandoOperando());
    }

    @Override
    public void por(Calculadora calculadora) {
        calculadora.setOperacion(Operacion.MULTIPLICACION);
        calculadora.setEstado(new EstadoEsperandoOperando());
    }

    @Override
    public void dividido(Calculadora calculadora) {
        calculadora.setOperacion(Operacion.DIVISION);
        calculadora.setEstado(new EstadoEsperandoOperando());
    }

    @Override
    public String mostrar(Calculadora calculadora) {
        return String.valueOf(calculadora.getValorAcumulado());
    }

    @Override
    public String nombre() {
        return "Inicial";
    }

    @Override
    public void borrar(Calculadora calculadora) {
        calculadora.setValorAcumulado(0);
    }
}