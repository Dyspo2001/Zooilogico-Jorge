package Zoo.Insecto;

import java.util.Random;

public class Escarabajo extends Insecto {

    private double pesoBolaGramos;

    public Escarabajo() {
        super();
        this.numeroPatas = 8;
        this.color = COLORES[3];
        this.tieneAlas = true;
    }

    public Escarabajo (String nombre, int edad, float peso, int numeroPatas, boolean tieneAlas, String color) {
        super(nombre, edad, peso, numeroPatas, tieneAlas, color);
    }

    @Override
    public void moverse() {
        Random r = new Random();
        int random = r.nextInt(10);

        if (random == 0) {
            System.out.println(this.getNombre() + "Camina lentamente hacia adelante...");
        } else if (random >= 3 && random <= 6) {
            System.out.println(this.getNombre() + "Bate las alas con fuerza y se va volando");
        } else {
            System.out.println(this.getNombre() + "Se queda posado, sin hacer absolutamente nada");
        }
    }

    public void empujarBola(int pesoBolaGramos) {

        System.out.println("El escarabajo esta intentando mover la bola...");

        if (pesoBolaGramos >= 50 && pesoBolaGramos <= 100) {
            System.out.println("El escarabajo mueve la bola con esfuerzo.");

        } else if (pesoBolaGramos < 50) {
            System.out.println("El escarabajo mueve la bola con facilidad.");

        } else if (pesoBolaGramos > 100) {
            System.out.println("La bola es demasiado pesada para el escarabajo.");
        }
    }

    public double protegerseExoesqueleto(double golpeRecibido) {

        System.out.println("El escarabajo se protege con su exoesqueleto.");

        double reduccionBase = golpeRecibido * 0.30;
        double reduccionAdicional = (golpeRecibido * 0.03) * 3;

        double golpeFinal = golpeRecibido - reduccionBase - reduccionAdicional;

        System.out.println("Golpe inicial: " + golpeRecibido);
        System.out.println("Golpe final: " + golpeFinal);

        if (golpeFinal > 1000) {
            System.out.println("El escarabajo muere.");
        } else {
            System.out.println("El escarabajo se protege con éxito.");
        }

        return golpeFinal;
    }

    @Override
    public void verAnimal() {
        Random random = new Random();
        Runnable[] acciones = {
                this::comer,
                this::dormir,
                this::moverse,
                this::moverAntenas,
                this::buscarRefugio,
                this::detectarVibraciones,

                //Estas dos siguientes lineas las he tenido que buscar con IA,
                // no tenia ni idea porque fallaba la porqueria esta en verdad,
                // al tener parametros y return hay que hacerlo de esta manera

                () -> this.protegerseExoesqueleto(random.nextInt(2001)),
                () -> this.empujarBola(random.nextInt(150) + 1)
        };
    }
}
