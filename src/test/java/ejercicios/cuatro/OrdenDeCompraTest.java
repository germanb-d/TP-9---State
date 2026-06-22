package ejercicios.cuatro;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrdenDeCompraTest {

    @Test
    void ordenNuevaComienzaIniciada() {
        OrdenDeCompra orden = new OrdenDeCompra();

        assertEquals(OrdenDeCompra.Estado.INICIADA, orden.estado());
    }

    @Test
    void sePuedeAgregarProductoMientrasEstaIniciada() {

        OrdenDeCompra orden = new OrdenDeCompra();

        Producto producto = new Producto("Mouse", 100);

        orden.agregarProducto(producto);

        assertEquals(1, orden.productos().size());
    }

    @Test
    void confirmarCompraPasaAPreparacion() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        assertEquals(OrdenDeCompra.Estado.EN_PREPARACION, orden.estado());
    }

    @Test
    void confirmarCompraCalculaMonto() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.agregarProducto(new Producto("Teclado", 200));

        orden.confirmarCompra();

        assertEquals(300, orden.monto());
    }

    @Test
    void noSePuedeConfirmarSinProductos() {

        OrdenDeCompra orden = new OrdenDeCompra();

        IllegalStateException ex = assertThrows(IllegalStateException.class, orden::confirmarCompra);

        assertEquals(OrdenDeCompra.MSG_ERROR_SIN_PRODUCTOS, ex.getMessage());
    }

    @Test
    void enviarDesdePreparacionPasaAEnviada() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        orden.enviar();

        assertEquals(OrdenDeCompra.Estado.ENVIADA, orden.estado());
    }

    @Test
    void enviarGeneraNumeroSeguimiento() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        orden.enviar();

        assertNotNull(orden.numeroSeguimiento());
    }

    @Test
    void cancelarDesdeIniciadaFunciona() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.cancelar();

        assertEquals(OrdenDeCompra.Estado.CANCELADA, orden.estado());
    }

    @Test
    void cancelarDesdePreparacionFunciona() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        orden.cancelar();

        assertEquals(OrdenDeCompra.Estado.CANCELADA, orden.estado());
    }

    @Test
    void noSePuedeAgregarProductoEnPreparacion() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> orden.agregarProducto(new Producto("Teclado", 200)));

        assertEquals(OrdenDeCompra.MSG_ERROR_AGREGAR_PRODUCTO, ex.getMessage());
    }

    @Test
    void noSePuedeAgregarProductoEnviada() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        orden.enviar();

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> orden.agregarProducto(new Producto("Teclado", 200)));

        assertEquals(OrdenDeCompra.MSG_ERROR_AGREGAR_PRODUCTO, ex.getMessage());
    }

    @Test
    void noSePuedeEnviarDesdeIniciada() {

        OrdenDeCompra orden = new OrdenDeCompra();

        IllegalStateException ex = assertThrows(IllegalStateException.class, orden::enviar);

        assertEquals(OrdenDeCompra.MSG_ERROR_ENVIAR, ex.getMessage());
    }

    @Test
    void noSePuedeConfirmarDosVeces() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        IllegalStateException ex = assertThrows(IllegalStateException.class, orden::confirmarCompra);

        assertEquals(OrdenDeCompra.MSG_ERROR_PREPARACION, ex.getMessage());
    }

    @Test
    void noSePuedeCancelarUnaOrdenEnviada() {

        OrdenDeCompra orden = new OrdenDeCompra();

        orden.agregarProducto(new Producto("Mouse", 100));

        orden.confirmarCompra();

        orden.enviar();

        IllegalStateException ex = assertThrows(IllegalStateException.class, orden::cancelar);

        assertEquals(OrdenDeCompra.MSG_ERROR_CANCELAR, ex.getMessage());
    }
}