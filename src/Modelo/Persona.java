package Modelo;

public abstract class Persona {

    protected String idPersona;
    protected String nombre;
    protected char genero;
    protected int edad;
    protected String direccion;
    protected Vehiculo vehiculo;

    public Persona(String idPersona, String nombre, char genero, int edad, String direccion, Vehiculo vehiculo) {

        this.nombre = nombre;
        this.direccion = direccion;
        this.idPersona = idPersona;
        this.genero = genero;
        this.edad = edad;
        this.vehiculo = vehiculo;
    }

    public String getNombre() {
        return nombre;
    }

    public char getGenero() {
        return genero;
    }

    public int getEdad() {
        return edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    @Override
    public String toString() {
        return "Persona{" + "idPersona=" + idPersona + ", nombre=" + nombre + ", genero=" + genero + ", edad=" + edad + ", direccion=" + direccion + ", vehiculo=" + vehiculo + '}';
    }

}
