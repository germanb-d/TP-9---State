package ejercicios.tres;

public class Debil implements EstadoGolondrina {

    @Override
    public void realizarDeseo(Golondrina golondrina) {
        golondrina.comer(50);
    }
}