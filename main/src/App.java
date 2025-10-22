public class App {
    public static void main(String[] args) throws Exception {
        
        Empresa Sistemas = new Empresa();
        //Creacion de objectos
        
        Desarrollador derr1 = new Desarrollador("Jose", 3000.0, "Java");
        Gerente ger1 = new Gerente("Charlie", 50000.0, "Admin");
        Desarrollador derr2 = new Desarrollador("Yasmin", 25000.0, "Python");
       
        //polimorfismo
        
        System.out.println("Empresa de Sistemas");
        Sistemas.mostrarInformacion(derr1);
        Sistemas.mostrarInformacion(derr2);
        Sistemas.mostrarInformacion(ger1);

        //Ordenamineto y Busqueda
        Empleado[] listadoEmpleados = {derr1, derr2, ger1};
        System.out.println("EJERCICIO 4 : ");
        System.out.println("Sueldos antes de ordenar: 3000.0 , 50000.0  , 25000.0");
        //llamamos al metodo de ordenamiento
        Sistemas.ordenarPorSueldo(listadoEmpleados);

        System.out.println("\n Lista ordenada de sueldos:");
            for(Empleado emp : listadoEmpleados){
                System.out.println(emp.mostrarDatos());
            }

            System.out.println("=============================");


            // Busqueda lineal

        System.out.println("EJERCICIO 5: BUSQUEDA LINEAL");
        Empleado encontrado = Sistemas.buscarPorNombre(listadoEmpleados, "Charlie");
            if(encontrado != null){
                System.out.println("Datos del empleado encontrado: "+ encontrado.mostrarDatos());

            }

            Sistemas.buscarPorNombre(listadoEmpleados, "Michael");
    }
}
