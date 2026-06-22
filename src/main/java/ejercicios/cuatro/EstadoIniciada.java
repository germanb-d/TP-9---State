package ejercicios.cuatro;

public class EstadoIniciada implements EstadoOrden {

    @Override
    public void agregarProducto(OrdenDeCompra orden, Producto producto) {

        orden.getProductosInternos().add(producto);
    }

    @Override
    public void confirmarCompra(OrdenDeCompra orden) {

        if (orden.getProductosInternos().isEmpty()) {
            throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_SIN_PRODUCTOS);
        }

        orden.setMonto(orden.calcularMonto());

        orden.cambiarEstado(OrdenDeCompra.Estado.EN_PREPARACION, new EstadoEnPreparacion());
    }

    @Override
    public void enviar(OrdenDeCompra orden) {

        throw new IllegalStateException(OrdenDeCompra.MSG_ERROR_ENVIAR);
    }

    @Override
    public void cancelar(OrdenDeCompra orden) {

        orden.cambiarEstado(OrdenDeCompra.Estado.CANCELADA, new EstadoCancelada());
    }
}