package es.cifpcarlosiii.ed1damdist.tarea4;

/**
 * Representa un gato, un tipo de mamífero doméstico.
 */
public class Gato extends Mamifero {

    /**
     * Número de pelos del gato.
     */
    private int pelos;

    /**
     * Constructor que inicializa el nombre del gato.
     *
     * @param nombre Nombre del gato.
     */
    public Gato(String nombre) {
        super(nombre);
    }

    /**
     * Describe cómo duerme los gato.
     */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    /**
     * Acción de maullar propia de un gato.
     */
    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**
     * Indica con qué otro animal se relaciona este gato.
     *
     * @param p Animal con el que se relaciona.
     */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.toString());
    }

    /**
     * Devuelve el número de pelos del gato.
     *
     * @return Número de pelos.
     */
    public int getPelos() {
        return pelos;
    }

    /**
     * Establece el número de pelos del gato.
     *
     * @param pelos Nuevo número de pelos.
     */
    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
}
