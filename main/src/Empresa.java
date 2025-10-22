public class Empresa {

    public void mostrarInformacion(Empleado empleado){
        System.out.println(empleado.mostrarDatos());
    }

    //ordenamiento por sueldo
    public void ordenarPorSueldo(Empleado[] empleados){
        for (int i = 0; i < empleados.length - 1; i++) {
    for (int j = 0; j < empleados.length - 1 - i; j++) {
        if (empleados[j].getSueldo() < empleados[j + 1].getSueldo()) {
            Empleado aux = empleados[j];
            empleados[j] = empleados[j + 1];
            empleados[j + 1] = aux;
             }
        }
    }
}

public Empleado buscarPorNombre(Empleado[] empleados, String nombreBuscado) {
    //recorre el array lineal
    for(Empleado empleado : empleados){ 
        // se usa equals para comparar objectos
        if(empleado.getNombre().equals(nombreBuscado)){
            System.out.println("[Nombre Buscado] Empleado: "+ nombreBuscado + " = Encontrado");
            return empleado;
        }

    } System.out.println("[Busqueda] ha ocurrido un error: "+ nombreBuscado + " = No encontrado");
        return null;
}



}
