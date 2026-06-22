package ejercicios.uno;

public class Puerta {

    private EstadoPuerta estado;

    public Puerta() {
        this.estado = new Cerrada();
    }

    public String estado() {
        return estado.estado();
    }

    public void abrir() {
        estado.abrir(this);
    }

    public void cerrar() {
        estado.cerrar(this);
    }

    public void cambiarEstado(EstadoPuerta nuevoEstado) {
        this.estado = nuevoEstado;
    }
}