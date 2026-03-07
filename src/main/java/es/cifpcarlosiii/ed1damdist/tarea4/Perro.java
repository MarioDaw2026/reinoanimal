package es.cifpcarlosiii.ed1damdist.tarea4;

public class Perro extends Mamifero {
    /**Método Perro extendido de Mamifero*/

    /**Constructor devuelve el nombre del perro
     * @param nombre*/
    public Perro(String nombre) {
        super(nombre);
    }

    /**Metodos que devuelven las necesidades básicas de los perros*/
    @Override
    void dormir() {
        System.out.println("El perro debe dormir en funcion del ejericio que realiza");
    }

    void ladrar() {
        System.out.println("Es una labor social de guarda");
    }

    void gruñir() {
        System.out.println("Es un sonido ronco y sostenido");
    }

    /**Metodo que recibe por atributos el objeto animal
     * recoge el valor de p.ToString
     * @param p */
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el perro: " + p.ToString());
    }
}
