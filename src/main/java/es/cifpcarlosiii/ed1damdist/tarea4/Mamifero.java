package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Representa un mamífero, un tipo de animal que se caracteriza
 * por la reproducción vivípara y otras varias caracteristicas.
 */
public class Mamifero extends Animal {

    /**
     * Constructor que inicializa el nombre del mamífero.
     *
     * @param nombre Nombre del mamífero.
     */
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**
     * Describe la reproducción de los mamíferos.
     */
    @Override
    void reproducir() {
        System.out.println("La reproducción es vivípara");
    }

    /**
     * Indica con qué otro animal se relaciona este mamífero.
     *
     * @param m Animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamífero: " + m.toString());
    }
}