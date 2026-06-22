package ejercicios.tres;

public class Main {
    public static void main(String[] args) {

        Golondrina pepa = new Golondrina();

        System.out.println(pepa.energia()); //en 45 esta debil

        pepa.realizarDeseo(); // 50x5 = 250 ; 250 + 45=295 ahora esta normal

        System.out.println(pepa.energia());

        pepa.comer(100); //pasa a 795 y esta euforica

        pepa.realizarDeseo(); //vuela 10km y resta 30j

        System.out.println(pepa.energia());
    }
}
