package ejercicios.dos;

public class Calculadora {

    public static final String MSG_ESTADO_ERROR =
            "La calculadora está en estado de error";

    private Estado estado;
    private double valorAcumulado;
    private Operacion operacion;

    public Calculadora() {
        reset();
    }

    public void reset() {
        estado = new EstadoInicial();
        valorAcumulado = 0;
    }

    public void valor(double valor) {
        estado.valor(this, valor);
    }

    public void mas() {
        estado.mas(this);
    }

    public void menos() {
        estado.menos(this);
    }

    public void por() {
        estado.por(this);
    }

    public void dividido() {
        estado.dividido(this);
    }

    public void borrar() {
        estado.borrar(this);
    }

    public String mostrar() {
        return estado.mostrar(this);
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public double getValorAcumulado() {
        return valorAcumulado;
    }

    public void setValorAcumulado(double valorAcumulado) {
        this.valorAcumulado = valorAcumulado;
    }

    public Operacion getOperacion() {
        return operacion;
    }

    public void setOperacion(Operacion operacion) {
        this.operacion = operacion;
    }
}