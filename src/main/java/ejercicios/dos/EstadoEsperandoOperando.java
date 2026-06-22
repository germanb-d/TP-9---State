package ejercicios.dos;

public class EstadoEsperandoOperando implements Estado {

    @Override
    public void valor(Calculadora calculadora, double valor) {

        switch (calculadora.getOperacion()) {

            case SUMA -> calculadora.setValorAcumulado(calculadora.getValorAcumulado() + valor);

            case RESTA -> calculadora.setValorAcumulado(calculadora.getValorAcumulado() - valor);

            case MULTIPLICACION -> calculadora.setValorAcumulado(calculadora.getValorAcumulado() * valor);

            case DIVISION -> {

                if (valor == 0) {
                    calculadora.setEstado(new EstadoError());
                    return;
                }

                calculadora.setValorAcumulado(calculadora.getValorAcumulado() / valor);
            }
        }

        calculadora.setEstado(new EstadoInicial());
    }

    @Override
    public void mas(Calculadora calculadora) {
        calculadora.setEstado(new EstadoError());
    }

    @Override
    public void menos(Calculadora calculadora) {
        calculadora.setEstado(new EstadoError());
    }

    @Override
    public void por(Calculadora calculadora) {
        calculadora.setEstado(new EstadoError());
    }

    @Override
    public void dividido(Calculadora calculadora) {
        calculadora.setEstado(new EstadoError());
    }

    @Override
    public String mostrar(Calculadora calculadora) {
        calculadora.setEstado(new EstadoError());
        return Calculadora.MSG_ESTADO_ERROR;
    }

    @Override
    public String nombre() {
        return "EsperandoOperando";
    }

    @Override
    public void borrar(Calculadora calculadora) {
        calculadora.reset();
    }
}