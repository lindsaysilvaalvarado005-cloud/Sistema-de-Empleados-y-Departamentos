package ec.edu.epn;

public abstract class Empleado {
    private String id;
    private String nombre;
    private String departamento;

    public Empleado(String id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre!=null && !nombre.isBlank()){
            this.nombre = nombre;
        }
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if(departamento!=null && !departamento.isBlank()){
            this.departamento = departamento;
        }
    }

    public String mostrarInfo() {
        return nombre + "("+departamento+")" ;
    }

    public abstract double calcularSalario();
    public abstract String getTipoEmpleado();
    public abstract double calcularBonificacion();
}
