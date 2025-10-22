public class Desarrollador extends Empleado{
    private String lenguaje;


    // constructor

    public Desarrollador(String nombre, Double sueldo,String lenguaje){
        super(nombre, sueldo);
        this.lenguaje = lenguaje;
    }

    // constructor

    public String getLenguaje(){
        return lenguaje;
    }

    public void setLenguaje(String lenguaje){
        this.lenguaje = lenguaje;
    }

    //polimorfismo
    @Override
    public String mostrarDatos(){
        return "Desarrollador: "+ getNombre()+ ", Lenguaje: "+ this.lenguaje + ", Sueldo: "+ this.getSueldo();
    }

}
