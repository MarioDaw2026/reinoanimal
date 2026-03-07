package es.cifpcarlosiii.ed1damdist.tarea4;

public class Animal {
/**Clase animal*/

    private String nombre;

    /**Constructor de animal
     * con parametros para asignarle un nombre
     * @param nombre*/
    public Animal(String nombre) {
        this.nombre = nombre;
    }
    /**Métodos que indica las necesidades
     * del animal*/
    void comer() {
        System.out.println("Necesita comer diarimente para sobrevivir");
    }

    void dormir() {
        System.out.println("Dormir es indispensable para descansar");
    }

    void reproducir() {
        System.out.println("Originar nuevos seres vivos");
    }

    /**Metodo para relacionar el animal
     * Recibimos como parametro al objeto de animal
     * e imprimimos su nombre
     * @param a*/
    void relacionar(Animal a) {
        System.out.println("Con el animal: " + a.getNombre());
    }

    /**Ambos  que devuelven el nombre del animal
    * @return nombre del animal */
    String ToString() {
        return this.getNombre();
    }

    private String getNombre() {
        return nombre;
    }

    /**Metodo que añade el nombre
    * que recibe el parametro de nombre
    * @param nombre*/
    private void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
