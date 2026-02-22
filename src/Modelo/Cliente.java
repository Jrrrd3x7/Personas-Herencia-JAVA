package Modelo;

import java.util.Date;

public class Cliente extends Persona {

    private String idCliente;
    private Date fechaRegistro;
    private boolean vip;

    public Cliente(String idCliente, Date fechaRegistro, boolean vip, String idPersona, String nombre, char genero, int edad, String direccion, Vehiculo vehiculo) {
        super(idPersona, nombre, genero, edad, direccion, vehiculo);
        this.idCliente = idCliente;
        this.vip = true;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return super.toString() + "Cliente{" + "idCliente=" + idCliente + ", fechaRegistro=" + fechaRegistro + ", vip=" + vip + '}';
    }

}
