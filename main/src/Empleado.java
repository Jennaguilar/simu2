public class Empleado {
    private String nombre;
    private Double sueldo;


    // constructor
    public Empleado(String nombre, Double sueldo){
        this.nombre = nombre;
        this.sueldo = sueldo;
    }


    // getter y setter

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

     public Double getSueldo(){
        return sueldo;
    }

    public void setSueldo(Double sueldo){
        this.sueldo = sueldo;
    }


    public String mostrarDatos(){
        return "Empleado: "+ this.nombre + "- Sueldo: "+ this.sueldo; 
    }


}
