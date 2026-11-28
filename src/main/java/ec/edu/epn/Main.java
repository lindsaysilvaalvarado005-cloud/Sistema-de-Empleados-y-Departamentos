package ec.edu.epn;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Departamento ventas=new Departamento("Ventas");
        Departamento tecnologia=new Departamento("Tecnologia");
        Departamento recursosHumanos=new Departamento("Recursos Humanos");

        Empleado emp1=new EmpleadoPermanente("001","Juan Perez","Ventas",2800,4);
        ventas.agregarEmpleado(emp1);
        Empleado emp2=new EmpleadoPermanente("002","Maria Garcia ","Ventas",2500,3);
        ventas.agregarEmpleado(emp2);
        Empleado emp3=new EmpleadoTemporal("003","Carlos Lopez ","Ventas",20,36);
        ventas.agregarEmpleado(emp3);
        Empleado emp4=new EmpleadoTemporal("004","Ana Martinez ","Ventas",25,45);
        ventas.agregarEmpleado(emp4);


        Empleado emp5=new EmpleadoPermanente("005","Pedro Sanchez","Tecnologia",3200,4);
        tecnologia.agregarEmpleado(emp5);
        Empleado emp6=new EmpleadoPermanente("006","Laura Torres ","Tecnologia",3000,3);
        tecnologia.agregarEmpleado(emp6);
        Empleado emp7=new EmpleadoTemporal("007","Diego Ruiz ","Tecnologia",28,81);
        tecnologia.agregarEmpleado(emp7);
        Empleado emp8=new EmpleadoTemporal("008","Sofia Castro ","Tecnologia",25,40);
        tecnologia.agregarEmpleado(emp8);


        Empleado emp9=new EmpleadoPermanente("009","Roberto Flores","Recursos Humanos",2700,4);
        recursosHumanos.agregarEmpleado(emp9);
        Empleado emp10=new EmpleadoPermanente("010","Valeria Gomez  ","Recursos Humanos",2400,3);
        recursosHumanos.agregarEmpleado(emp10);
        Empleado emp11=new EmpleadoTemporal("011","Miguel Rios  ","Recursos Humanos",20,70);
        recursosHumanos.agregarEmpleado(emp11);
        Empleado emp12=new EmpleadoTemporal("012","Carmen Silva  ","Recursos Humanos",25,50);
        recursosHumanos.agregarEmpleado(emp12);


        ventas.mostrarResumen();
        System.out.println("==========================================================");
        tecnologia.mostrarResumen();
        System.out.println("==========================================================");
        recursosHumanos.mostrarResumen();
        System.out.println("==========================================================");

        double nominaVentas=ventas.calcularNominaDepartamento();
        double nominaTecnologia=tecnologia.calcularNominaDepartamento();
        double nominaRH=recursosHumanos.calcularNominaDepartamento();

        System.out.println("\n=======RESUMEN GENERAL=======");
        if(nominaVentas>=nominaTecnologia&&nominaVentas>=nominaRH){
            System.out.println("Departamento con mayor nomina: "+ventas.getNombreDepartamento()+"($"+nominaVentas+")");
        } else if (nominaTecnologia>=nominaVentas && nominaTecnologia>=nominaRH) {
            System.out.println("Departamento con mayor nomina: "+tecnologia.getNombreDepartamento()+"($"+nominaTecnologia+")");
        }else{
            System.out.println("Departamento con mayor nomina: "+recursosHumanos.getNombreDepartamento()+"($"+nominaRH+")");
        }

        Empleado[] empleados = {emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8, emp9, emp10, emp11, emp12};

        Empleado top1 = null;
        Empleado top2 = null;
        Empleado top3 = null;

        for (int i = 0; i < empleados.length; i++) {
            Empleado actual = empleados[i];
            if (top1 == null || actual.calcularSalario() > top1.calcularSalario()) {
                top3 = top2;
                top2 = top1;
                top1 = actual;
            } else if (top2 == null || actual.calcularSalario() > top2.calcularSalario()) {
                top3 = top2;
                top2 = actual;
            } else if (top3 == null || actual.calcularSalario() > top3.calcularSalario()) {
                top3 = actual;
            }
        }

        System.out.println("\nTop 3 empleados mejor pagados de toda la empresa: ");
        System.out.println("1. " + top1.getNombre() + " (" + top1.getDepartamento() + ") -  $" + String.format("%.2f", top1.calcularSalario()));
        System.out.println("2. " + top2.getNombre() + " (" + top2.getDepartamento() + ") -  $" + String.format("%.2f", top2.calcularSalario()));
        System.out.println("3. " + top3.getNombre() + " (" + top3.getDepartamento() + ") -  $" + String.format("%.2f", top3.calcularSalario()));

        double totalNominaEmpresa=nominaVentas+nominaTecnologia+nominaRH;

        double bonificacionVentas=ventas.calcularBonificacionTotal();
        double bonificacionTecnologia=tecnologia.calcularBonificacionTotal();
        double bonificacionRH=recursosHumanos.calcularBonificacionTotal();

        double totalBonificacionesEmpresa=bonificacionVentas+bonificacionTecnologia+bonificacionRH;

        System.out.println("\nTotal nomina de la empresa: $"+String.format("%.2f",totalNominaEmpresa));
        System.out.println("Total bonificaciones de la empresa: $"+String.format("%.2f",totalBonificacionesEmpresa));
    }
}