package Modelo;

public class Empleado extends Persona {

    private String idEmpleado;
    private double sueldo;

    public Empleado(String idPersona, String nombre, char genero, int edad, String direccion, String idEmpleado, double sueldo, Vehiculo vehiculo) {
        super(idPersona, nombre, genero, edad, direccion, vehiculo);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;

    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return super.toString() + "Empleado{" + "idEmpleado=" + idEmpleado + ", sueldo=" + sueldo + " euros";
    }

}
