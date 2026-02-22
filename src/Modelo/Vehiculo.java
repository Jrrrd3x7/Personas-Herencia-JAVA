package Modelo;

public class Vehiculo {

    private String idVehiculo;

    public Vehiculo(String idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "idVehiculo=" + idVehiculo + '}';
    }

}
