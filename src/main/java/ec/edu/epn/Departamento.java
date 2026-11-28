package ec.edu.epn;

public class Departamento {
    private String nombreDepartamento;
    private Empleado empleado1;
    private Empleado empleado2;
    private Empleado empleado3;
    private Empleado empleado4;
    private Empleado empleado5;
    private Empleado empleado6;
    private int cantidadEmpleados;

    public Departamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
        this.cantidadEmpleados = 0;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void agregarEmpleado(Empleado e){
        if(e!=null){
            if(empleado1==null){
                empleado1=e;
                cantidadEmpleados++;
            } else if (empleado2==null) {
                empleado2=e;
                cantidadEmpleados++;
            } else if (empleado3==null) {
                empleado3=e;
                cantidadEmpleados++;
            } else if (empleado4==null) {
                empleado4=e;
                cantidadEmpleados++;
            } else if (empleado5==null) {
                empleado5=e;
                cantidadEmpleados++;
            } else if (empleado6==null) {
                empleado6=e;
                cantidadEmpleados++;
            }else {
                System.out.println("Espacio lleno.");
            }
        }
    }

    public double calcularNominaDepartamento(){
       double totalNomina=0.0;
       if(empleado1!=null){
           totalNomina+=empleado1.calcularSalario();
       }

       if (empleado2!=null) {
           totalNomina+=empleado2.calcularSalario();
       }

       if (empleado3!=null) {
           totalNomina+=empleado3.calcularSalario();
       }

       if (empleado4!=null) {
           totalNomina+=empleado4.calcularSalario();
       }

       if (empleado5!=null) {
           totalNomina+=empleado5.calcularSalario();
       }

       if (empleado6!=null) {
           totalNomina+=empleado6.calcularSalario();
       }
       return totalNomina;
    }

    public double calcularBonificacionTotal(){
        double totalBonificacion=0.0;
        if(empleado1!=null){
            totalBonificacion+=empleado1.calcularBonificacion();
        }

        if (empleado2!=null) {
            totalBonificacion+=empleado2.calcularBonificacion();
        }

        if (empleado3!=null) {
            totalBonificacion+=empleado3.calcularBonificacion();
        }

        if (empleado4!=null) {
            totalBonificacion+=empleado4.calcularBonificacion();
        }

        if (empleado5!=null) {
            totalBonificacion+=empleado5.calcularBonificacion();
        }

        if (empleado6!=null) {
            totalBonificacion+=empleado6.calcularBonificacion();
        }

            return totalBonificacion;

    }

    public int contarEmpleadosPorTipo(String tipo){
        int contador=0;
        if(empleado1!=null && empleado1.getTipoEmpleado().equalsIgnoreCase(tipo)){
            contador++;
        }

        if (empleado2!=null && empleado2.getTipoEmpleado().equalsIgnoreCase(tipo)) {
            contador++;
        }

        if (empleado3!=null && empleado3.getTipoEmpleado().equalsIgnoreCase(tipo)) {
            contador++;
        }

        if (empleado4!=null && empleado4.getTipoEmpleado().equalsIgnoreCase(tipo)) {
            contador++;
        }

        if (empleado5!=null && empleado5.getTipoEmpleado().equalsIgnoreCase(tipo)) {
            contador++;
        }

        if (empleado6!=null && empleado6.getTipoEmpleado().equalsIgnoreCase(tipo)) {
            contador++;
        }
        return contador;
    }

    public Empleado obtenerEmpleadoMejorPagado(){
        Empleado mejor=null;
        double mayorSalario=0.0;

        if(empleado1!=null && empleado1.calcularSalario()>mayorSalario){
            mayorSalario+=empleado1.calcularSalario();
            mejor=empleado1;
        }

        if (empleado2!=null && empleado2.calcularSalario()>mayorSalario) {
            mayorSalario=empleado2.calcularSalario();
            mejor=empleado2;
        }

        if (empleado3!=null && empleado3.calcularSalario()>mayorSalario) {
            mayorSalario=empleado3.calcularSalario();
            mejor=empleado3;
        }

        if (empleado4!=null && empleado4.calcularSalario()>mayorSalario) {
            mayorSalario=empleado4.calcularSalario();
            mejor=empleado4;
        }

        if (empleado5!=null && empleado5.calcularSalario()>mayorSalario) {
            mayorSalario=empleado5.calcularSalario();
            mejor=empleado5;
        }

        if (empleado6!=null && empleado6.calcularSalario()>mayorSalario) {
            mayorSalario=empleado6.calcularSalario();
            mejor=empleado6;
        }

        return mejor;
    }

    public void mostrarResumen(){
        Empleado mejor=obtenerEmpleadoMejorPagado();
        System.out.println("=====DEPARTAMENTO: "+nombreDepartamento+"=====");
        System.out.println("Cantidad Empleados: "+cantidadEmpleados);
        System.out.println("- Permanentes: "+contarEmpleadosPorTipo("Permanente"));
        System.out.println("- Temporales: "+contarEmpleadosPorTipo("Temporal"));

        System.out.println("\nLista de empleados: ");
        if(empleado1!=null){
            System.out.println("1."+empleado1.getNombre()+"("+empleado1.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado1.calcularSalario()+"- Bonificacion: $"+empleado1.calcularBonificacion());
        }
        if(empleado2!=null){
            System.out.println("1."+empleado2.getNombre()+"("+empleado2.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado2.calcularSalario()+"- Bonificacion: $"+empleado2.calcularBonificacion());
        }
        if(empleado3!=null){
            System.out.println("1."+empleado3.getNombre()+"("+empleado3.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado3.calcularSalario()+"- Bonificacion: $"+empleado3.calcularBonificacion());
        }
        if(empleado4!=null){
            System.out.println("1."+empleado4.getNombre()+"("+empleado4.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado4.calcularSalario()+"- Bonificacion: $"+empleado4.calcularBonificacion());
        }
        if(empleado5!=null){
            System.out.println("1."+empleado5.getNombre()+"("+empleado5.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado5.calcularSalario()+"- Bonificacion: $"+empleado5.calcularBonificacion());
        }
        if(empleado6!=null){
            System.out.println("1."+empleado6.getNombre()+"("+empleado6.getTipoEmpleado()+")"+"- Salario:$"
                    +empleado6.calcularSalario()+"- Bonificacion: $"+empleado6.calcularBonificacion());
        }
        System.out.println("\nNomina total: $"+String.format("%.2f",calcularNominaDepartamento()));
        System.out.println("Bonificaciones totales: $"+String.format("%.2f",calcularBonificacionTotal()));
        if(mejor!=null){
            System.out.println("Empleado mejor pagado: "+mejor.getNombre()+"- $"+String.format("%.2f",mejor.calcularSalario()));
        }
    }

}
