package es.cifpcarlosiii.ed1damdist.tarea4;

public class Mamifero extends Animal {
    /**Clase mamifero extendido de animal*/

    /**Constructor con parametro que recibe nombre
     * @param nombre*/
    public Mamifero(String nombre) {
        super(nombre);
    }

    /**Impreme por pantalla como es la reproduccion del animal*/
    @Override
    void reproducir() {
        System.out.println("La reproduccion es vivipara");
    }

    /**Relacionamos el animal
     * Metemos en parametro al objeto animal
     * dede ese metodo llamamos al ToString del objeto
     * @param m*/
    @Override
    void relacionar(Animal m) {
        System.out.println("Con el mamifero: " + m.ToString());
    }

}
