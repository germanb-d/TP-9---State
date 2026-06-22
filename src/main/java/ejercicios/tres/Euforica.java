package ejercicios.tres;

public class Euforica implements EstadoGolondrina {

    @Override
    public void realizarDeseo(Golondrina golondrina) {
        golondrina.volar(5); //osea son 5 mas otras 5 si vuelve al lugar de origen
        golondrina.volar(5);
    }
}