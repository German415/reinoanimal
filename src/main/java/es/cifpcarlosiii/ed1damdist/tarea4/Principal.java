package es.cifpcarlosiii.ed1damdist.tarea4;
/**
 * Clase principal del programa. Contiene el método main
 * que demuestra el uso de la jerarquía de clases del reino animal.
 */

public class Principal {
    /**
     * Método principal que ejecuta el programa.
     *
     * @param args Argumentos de línea de comandos.
     */

    public static void main(String[] args) {

        /*
        Esquema de clases de reino-animal
                      Animal
                        |
                        |
                    Mamifero
                    /       \
                   /         \
              Perro          Gato
        */

        Animal ani = new Animal("Animal común");
        Mamifero mami = new Mamifero("Mamífero común");
        Perro toby = new Perro("Toby");
        Gato isidoro = new Gato("Isidoro");
        isidoro.setPelos(4);

        ani = isidoro;

        Gato g = (Gato) ani;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];
        array[0] = ani;
        array[1] = mami;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {

            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");
                ((Perro) array[i]).ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");
                ((Gato) array[i]).maullar();
            }
        }
    }
}

