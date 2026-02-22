package Controlador;

import Modelo.Cliente;
import Modelo.Empleado;
import Modelo.Persona;
import Modelo.Vehiculo;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class ControladorPersonas extends Persona {

    public static ArrayList<Persona> personas = new ArrayList<>();
    public static ArrayList<Cliente> clientes = new ArrayList<>();
    public static ArrayList<Empleado> empleados = new ArrayList<>();
    public static ArrayList<Vehiculo> matriculas = new ArrayList<>();

    public ControladorPersonas(String idPersona, String nombre, char genero, int edad, String direccion, Vehiculo vehiculo) {
        super(idPersona, nombre, genero, edad, direccion, vehiculo);
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("---Seleccione una opcion---");
        System.out.println("1- Dar de alta");
        System.out.println("2- Dar de baja");
        System.out.println("3- Modificar");
        System.out.println("4- Mostrar");
        System.out.println("5- Buscar");
        System.out.println("6- Mostrar todas las personas");
        System.out.println("7- Salir");
        int option = sc.nextInt();

        return option;
    }

    public static void darAlta() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indique su nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Inserte su DNI: ");
        String idPersona = sc.nextLine();
        Persona persona = personaExiste(idPersona);
        if (persona == null) {

            System.out.println("Indique su edad: ");
            int edad = sc.nextInt();
            sc.nextLine();
            System.out.println("Indique su direccion: ");
            String direccion = sc.nextLine();

            System.out.println("Indique su genero: ");
            char genero = sc.next().charAt(0);
            sc.nextLine();
            if (Character.toUpperCase(genero) == 'H') {
                System.out.println("Hombre");
            } else if (Character.toUpperCase(genero) == 'M') {
                System.out.println("Mujer");
            } else {
                System.err.println("Eleccion no disponible!");
            }
            Vehiculo vehiculo = null;
            System.out.println("Tiene vehiculo? ");
            String tieneVehiculo = sc.nextLine().toLowerCase();
            switch (tieneVehiculo) {
                case "si":
                    System.out.println("Ingrese matricula: ");
                    String matricula = sc.nextLine();
                    vehiculo = vehiculoExiste(matricula);
                    if (vehiculo == null) {
                        vehiculo = new Vehiculo(matricula);
                        matriculas.add(vehiculo);
                    } else {
                        System.err.println("Vehiculo en uso!");
                    }
                    break;

                case "no":
                    System.out.println("Gracias por contribuir al medio ambiente ahahahaha");
                    break;
                default:
                    System.out.println("Eleccion no disponible!");
                    break;
            }

//Ctrl + Shift + C :para comentar muchas lineas a la vez 
//        switch (Character.toUpperCase(genero)) {
//            case 'H' -> System.out.println("Hombre");
//            case 'M' -> System.out.println("Mujer");
//            default -> System.err.println("Eleccion no disponible!");
//        }
            System.out.println("Dar de alta a cliente o a empleado?");
            System.out.println("1- Empleado");
            System.out.println("2- Cliente");
            String alta = sc.nextLine().toLowerCase();
            switch (alta) {

                case "1", "empleado":
                    System.out.println("Indique ID Empleado: ");
                    String idEmpleado = sc.nextLine();
                    Empleado empleado = empleadoExiste(idEmpleado);
                    System.out.println("Indique sueldo del empleado");
                    double sueldo = sc.nextDouble();
                    if (empleado == null) {
                        Empleado e1 = new Empleado(idPersona, nombre, genero, edad, direccion, idEmpleado, sueldo, vehiculo);
                        personas.add(e1);
                        empleados.add(e1);

                        System.out.println("Empleado Registrado!");
                        break;
                    } else {
                        System.err.println("El empleado ya existe!");
                    }
                    break;

                case "2", "cliente":
                    Date date = new Date();
                    System.out.println("Indique ID cliente: ");
                    String idCliente = sc.nextLine().toLowerCase();
                    Cliente cliente = clienteExiste(idCliente);
                    if (cliente == null) {
                        System.out.println("Es Cliente VIP? (TRUE/FALSE)");
                        boolean vip = sc.nextBoolean();

                        Cliente c1 = new Cliente(idCliente, date, vip, idPersona, nombre, genero, edad, direccion, vehiculo);
                        personas.add(c1);
                        // clientes.add(c1);

                        System.out.println("Cliente registrado!");

                        break;
                    } else {
                        System.err.println("El cliente ya existe!");
                    }

                default:

                    System.err.println("Eleccion no disponible.");
                    darAlta();
                    break;
            }
        } else {
            System.err.println("Este ID ya esta en uso!!");
            darAlta();
        }
    }

    public static void darBaja() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dar de baja a empleado o cliente?");
        System.out.println("1- Empleado");
        System.out.println("2- Cliente");
        String baja = sc.nextLine().toLowerCase();
        switch (baja) {
            case "1", "empleado":
                System.out.println("ID Empleado:");
                String idEmpleado = sc.nextLine();
                Empleado empleado = empleadoExiste(idEmpleado);
                if (empleado != null) {
                    personas.remove(empleado);
                    empleados.remove(empleado);
                    System.out.println("Empleado eliminado!");
                    break;
                } else {
                    System.err.println("Empleado no existe!!");

                }
            case "2", "cliente":
                System.out.println("ID Cliente:");
                String idCliente = sc.nextLine();
                Cliente cliente = clienteExiste(idCliente);
                if (cliente != null) {
                    System.out.println("Cliente elminado!");
                    personas.remove(cliente);
                    clientes.remove(cliente);
                    break;
                } else {
                    System.err.println("Cliente no existe!");
                }
        }
    }

    public static void modificar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese ID de persona a modificar:   ");
        String idPersona = sc.nextLine();
        Persona persona = personaExiste(idPersona);
        if (persona == null) {
            System.err.println("Persona no existe!");
            modificar();
        } else {
            System.out.println("Que datos desea modificar?");
            System.out.println("1- Nombre");
            System.out.println("2- Edad");
            System.out.println("3- Direccion");
            System.out.println("4- Genero");
            String modificar = sc.nextLine();
            switch (modificar) {
                case "1", "Nombre":
                    System.out.print("Ingrese el nuevo nombre de " + persona.getNombre());
                    String newName = sc.nextLine();
                    persona.setNombre(newName);
                    break;

                case "2,", "Edad":
                    System.out.println("Ingrese la nueva edad de " + persona.getEdad());
                    int edad = sc.nextInt();
                    persona.setEdad(edad);
                    break;
                case "3", "Direccion":
                    System.out.println("Ingrese la nueva direccion de  " + persona.getDireccion());
                    String direccion = sc.nextLine();
                    persona.setDireccion(direccion);
                    break;
                case "4", "Genero":
                    System.out.println("Ingrese el nuevo genero " + persona.getGenero());
                    char genero = sc.next().charAt(0);
                    persona.setGenero(genero);
                    break;
                default:
                    System.err.println("Eleccion no disponible!");
            }
        }
    }

    public static void mostrar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID Persona:");
        String idPersona = sc.nextLine();
        Persona persona = personaExiste(idPersona);
        if (persona != null) {
            System.out.println(persona);
        } else {
            System.err.println("No hay ninguna persona con ese ID!");
        }

    }

    public static void buscar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Indique el nombre de la persona: ");
        String nombre = sc.nextLine();
        Persona persona = buscarNombresPersona(nombre);
        if (persona == null) {

            System.err.println("Persona no encontrada");
        } else {

            System.out.println(persona);
        }
    }

    public static void mostrarTodo() {
        for (Persona mostrar : personas) {
            System.out.println(mostrar);
        }
    }

    public static boolean clienteVip(String idCliente) {
        for (Persona c : personas) {
            if (c.getIdPersona().equalsIgnoreCase(idCliente)) {
                return true;
            }
        }
        return false;
    }

    public static Cliente clienteExiste(String idCliente) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente().equalsIgnoreCase(idCliente)) {
                return cliente;
            }
        }
        return null;
    }

    public static Empleado empleadoExiste(String idEmpleado) {
        for (Empleado empleado : empleados) {
            if (empleado.getIdEmpleado().equalsIgnoreCase(idEmpleado)) {
                return empleado;
            }
        }
        return null;
    }

    public static Persona personaExiste(String idPersona) {
        for (Persona p : personas) {
            if (p.getIdPersona().equalsIgnoreCase(idPersona)) {
                return p;
            }
        }
        return null;
    }

    public static Vehiculo vehiculoExiste(String idVehiculo) {
        for (Vehiculo v : matriculas) {
            if (v.getIdVehiculo().equalsIgnoreCase(idVehiculo)) {
                return v;
            }
        }
        return null;
    }

    public static Persona buscarNombresPersona(String nombre) {
        for (Persona p : personas) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

}
