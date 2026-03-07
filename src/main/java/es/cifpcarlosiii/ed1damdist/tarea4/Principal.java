package es.cifpcarlosiii.ed1damdist.tarea4;

public class Principal {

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

        Gato g;
        g = (Gato) ani;
        System.out.println("pelos de gato: " + g.getPelos());

        Animal array[] = new Animal[4];

        array[0] = ani;
        array[1] = mami;
        array[2] = toby;
        array[3] = isidoro;

        for (int i = 0; i < array.length; i++) {
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}