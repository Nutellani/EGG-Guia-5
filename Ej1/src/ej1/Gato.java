package ej1;

public class Gato extends Animal {

    public Gato() {
        super();
    }

    public Gato(String nombre, String alimento, Integer edad, String raza) {
        super(nombre, alimento, edad, raza);
    }

    // ############ METHODS ############
    @Override
    public void alimentarse() {
        System.out.println("El Gato se ha alimentado ashei con " + this.alimento);
    }

}
