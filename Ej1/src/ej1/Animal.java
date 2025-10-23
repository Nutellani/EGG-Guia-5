package ej1;

public class Animal {
    
    protected String nombre;
    protected String alimento;
    protected Integer edad;
    protected String raza;

    public Animal() {
    }

    public Animal(String nommbre, String alimento, Integer edad, String raza) {
        this.nombre = nommbre;
        this.alimento = alimento;
        this.edad = edad;
        this.raza = raza;
    }
    
    // ############ GETTERS & SETTERS ############
    
    public String getNommbre() {
        return nombre;
    }

    public void setNommbre(String nommbre) {
        this.nombre = nommbre;
    }

    public String getAlimento() {
        return alimento;
    }

    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    // ############ METHODS ############
    
    public void alimentarse(){
    }
    
}
