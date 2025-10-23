package ej1;

public class Caballo extends Animal {
    
    public Caballo(){
        super();
    }
    
    public Caballo(String nombre, String alimento, Integer edad, String raza){
        super(nombre, alimento, edad, raza);
    }
    
    // ############ METHODS ############
    
    @Override
    public void alimentarse(){
        System.out.println("El Horse se ha alimentado con " + this.alimento);
    }
    
}
