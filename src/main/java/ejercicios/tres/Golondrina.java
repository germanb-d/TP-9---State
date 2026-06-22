package ejercicios.tres;

public class Golondrina {

    private static final int ENERGIA_INICIAL = 45;

    private double energia;

    public Golondrina() {
        this.energia = ENERGIA_INICIAL;
    }

    public void comer(double gramos) {
        energia += gramos * 5;
    }

    public void volar(double kilometros) {
        energia -= (kilometros + 10);
    }

    public double energia() {
        return energia;
    }

    public void realizarDeseo() {
        estadoActual().realizarDeseo(this);
    }

    private EstadoGolondrina estadoActual() {

        if (energia < 50) {
            return new Debil();
        }

        if (energia > 500) {
            return new Euforica();
        }

        return new Normal();
    }
}