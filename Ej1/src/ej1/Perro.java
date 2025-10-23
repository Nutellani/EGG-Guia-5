package ej1;

public class Perro extends Animal {

    public Perro(){
        super();
    }
    
    public Perro(String nombre, String alimento, Integer edad, String raza){
        super(nombre, alimento, edad, raza);
    }
    
    // ############ METHODS ############
    
    @Override
    public void alimentarse(){
        System.out.println("El Perro se ha alimentado con " + this.alimento);
    }
    
}
