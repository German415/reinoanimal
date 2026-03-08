package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Representa un animal genérico dentro del reino animal.
 * Contiene atributos y comportamientos comunes a todos los animales.
 */
public class Animal {

    /**
     * Nombre del animal.
     */
    private String nombre;

    /**
     * Constructor que inicializa el nombre del animal.
     *
     * @param nombre Nombre del animal.
     */
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Indica como el animal necesita comer para sobrevivir.
     */
    void comer() {
        System.out.println("Necesita comer diariamente para sobrevivir");
    }

    /**
     * Indica como el animal necesita dormir para descansar.
     */
    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    /**
     * Describe el proceso de reproducción del animal.
     */
    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**
     * Muestra con qué otro animal se relaciona este animal.
     *
     * @param a Animal con el que se relaciona.
     */
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**
     * Devuelve el nombre del animal.
     *
     * @return Nombre del animal.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del animal.
     *
     * @param nombre Nuevo nombre del animal.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve una representación en texto del animal.
     *
     * @return Nombre del animal.
     */
    @Override
    public String toString() {
        return this.getNombre();
    }
}