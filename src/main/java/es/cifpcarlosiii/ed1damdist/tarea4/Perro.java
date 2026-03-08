package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Representa un perro, un tipo de mamífero domesticado.
 */
public class Perro extends Mamifero {

    /**
     * Constructor que inicializa el nombre del perro.
     *
     * @param nombre Nombre del perro.
     */
    public Perro(String nombre) {
        super(nombre);
    }

    /**
     * Describe cómo duerme un perro.
     */
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en función del ejercicio que realiza");
    }

    /**
     * Acción de ladrar propia de un perro.
     */
    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    /**
     * Acción de gruñir propia de un perro.
     */
    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**
     * Indica con qué otro animal se relaciona este perro.
     *
     * @param p Animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.toString());
    }
}