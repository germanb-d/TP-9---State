package ejercicios.uno;

public class Abierta implements EstadoPuerta {

    @Override
    public void abrir(Puerta puerta) {
        System.out.println("No se puede abrir una puerta abierta");
    }

    @Override
    public void cerrar(Puerta puerta) {
        System.out.println("Cerrando la puerta...");
        puerta.cambiarEstado(new Cerrada());
    }

    @Override
    public String estado() {
        return "ABIERTA";
    }
}