public class Gerente extends Empleado{
    String departamento;


    //constructor
    public Gerente(String nombre, Double sueldo, String departamento){
        super(nombre, sueldo);
        this.departamento = departamento;
    }

    // getter y setter

    public String getDepartamento(){
        return departamento;
    }

    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }


    //polimorfismo
    @Override
    public String mostrarDatos() {
        return "Gerente: " + getNombre()+ "- Departamento: "+ getDepartamento()+ "- Sueldo: "+ getSueldo();
    }


}
