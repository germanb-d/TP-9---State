package ejercicios.cuatro;

import java.util.ArrayList;
import java.util.List;

public class OrdenDeCompra {

    public static final String MSG_ERROR_PREPARACION = "La orden solo puede pasar a preparacion desde iniciada";

    public static final String MSG_ERROR_SIN_PRODUCTOS = "La orden debe tener al menos un producto";

    public static final String MSG_ERROR_ENVIAR = "La orden solo puede enviarse desde en preparacion";

    public static final String MSG_ERROR_CANCELAR = "La orden no puede cancelarse en este estado";

    public static final String MSG_ERROR_AGREGAR_PRODUCTO = "No se pueden agregar productos en este estado";

    private Estado estado;
    private EstadoOrden comportamiento;

    private List<Producto> productos;
    private double monto;
    private String numeroSeguimiento;

    public OrdenDeCompra() {
        this.estado = Estado.INICIADA;
        this.comportamiento = new EstadoIniciada();

        this.productos = new ArrayList<>();
        this.monto = 0;
        this.numeroSeguimiento = null;
    }

    public void agregarProducto(Producto producto) {
        comportamiento.agregarProducto(this, producto);
    }

    public void confirmarCompra() {
        comportamiento.confirmarCompra(this);
    }

    public void enviar() {
        comportamiento.enviar(this);
    }

    public void cancelar() {
        comportamiento.cancelar(this);
    }

    public Estado estado() {
        return estado;
    }

    public double monto() {
        return monto;
    }

    public String numeroSeguimiento() {
        return numeroSeguimiento;
    }

    public List<Producto> productos() {
        return new ArrayList<>(productos);
    }

    protected void cambiarEstado(Estado estado, EstadoOrden comportamiento) {

        this.estado = estado;
        this.comportamiento = comportamiento;
    }

    protected double calcularMonto() {
        return productos.stream().mapToDouble(Producto::precio).sum();
    }

    protected String generarNumeroSeguimiento() {
        return "SEG-" + System.currentTimeMillis();
    }

    protected List<Producto> getProductosInternos() {
        return productos;
    }

    protected void setMonto(double monto) {
        this.monto = monto;
    }

    protected void setNumeroSeguimiento(String numeroSeguimiento) {
        this.numeroSeguimiento = numeroSeguimiento;
    }

    public enum Estado {
        INICIADA, EN_PREPARACION, ENVIADA, CANCELADA
    }
}