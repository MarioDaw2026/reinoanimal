package es.cifpcarlosiii.ed1damdist.tarea4;

public class Principal {

    public static void main(String[] args) {
    /**Método principal de animal*/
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

        /**Creación e instancia del objeto del animal*/
        Animal animal = new Animal("Selva");

        /**Creación e instancia del objeto de mamifero*/
        Mamifero mamifero = new Mamifero("ornitorrinco");

        /**Creación e instancia del objeto del perro*/
        Perro toby = new Perro("toby");

        /**Creación e instancia del objeto del gato*/
        Gato isidoro = new Gato("isidoro");
        isidoro.setPelos(4);

        /**Asignación a animal el objeto isidoro*/
        animal = isidoro;

        /**Llamada al objeto de gato y hace un casting a animal
         * Devolvemos los pelos del gato*/
        Gato g;
        g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        /**Creacion de array de 4 elementos*/
        Animal array[] = new Animal[4];

        /**Se asigna a cada hueco los objetos*/
        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        /**Recorremos el array creada*/
        for (int i = 0; i < array.length; i++) {
            /**Comprobamos si el elemtno es Perro
             * En el caso de que sea así vamos a devolver el valor de perro
             * Se llama a Perro, se le hace Casting y metemos los elementos
             * al array
             * Por último llamamos al metodo ladrar*/
            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }
            /**Comprobamos si el elemtno es Gato
             * En el caso de que sea así vamos a devolver el valor de gato
             * Se llama a Gato, se le hace Casting y metemos los elementos
             * al array
             * Por último llamamos al metodo maullar*/
            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }

    }
}
