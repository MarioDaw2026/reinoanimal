package es.cifpcarlosiii.ed1damdist.tarea4;

public class Gato extends Mamifero {
/**Método gato*/
    private int pelos;
    /**Constructor con parámetros de gato
    * permite asignarle el nombre al gato*/

    public Gato(String nombre) {
        super(nombre);
        
    }
    /**Métodos que saca por terminal
     * lo que ha hecho en el día
     * Metodo de maullar para indicar el sonido
     * que hace el gato */
    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    /**En este metodo recibe por parámetro
    * el objeto animal
    * Llama metodo toString dentro de Animal
    * Muestra que animal se relaciona con el gato*/
    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.ToString());
    }
    /**Metodo que nos devuelve los pelos del gato*/
    int getPelos() {
        return pelos;
    }
    /**Metodo que permite añadir los pelos del gato*/
    void setPelos(int pelos) {
        this.pelos = pelos;
    }
}
