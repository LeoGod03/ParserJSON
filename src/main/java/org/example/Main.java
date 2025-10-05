package org.example;

import org.example.modelo.Direccion;
import org.example.modelo.Empleado;
import org.example.modelo.Telefono;
import org.example.parser.ParserJSON;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ParserJSON parser = new ParserJSON();
    private static List<Empleado> empleados;

    public static void agregarEmpleado(){
        try {
            String nombre, apellido, calle, ciudad, estado, tipo, numero;
            int edad, opcionTelefonos;
            long cp;
            List<Telefono> telefonos = new ArrayList<>();

            System.out.println("Ingrese el nombre del empleado:");
            nombre = scanner.nextLine();

            System.out.println("Ingrese el apellido del empleado:");
            apellido = scanner.nextLine();

            System.out.println("Ingrese edad del empleado:");
            edad = scanner.nextInt();
            scanner.nextLine();

            Telefono f;
            do {
                System.out.println("Ingrese tipo del telefono del empleado:");
                tipo = scanner.nextLine();

                System.out.println("Ingrese numero del telefono del empleado:");
                numero = scanner.nextLine();

                f = new Telefono(tipo, numero);
                telefonos.add(f);

                System.out.println("¿Deseas agregar otro teléfono? 1 [SI], CUALQUIER OTRO NUMERO [NO]");
                opcionTelefonos = scanner.nextInt();
                scanner.nextLine();

            } while(opcionTelefonos == 1);

            System.out.println("Ingrese la calle del empleado:");
            calle = scanner.nextLine();

            System.out.println("Ingrese la ciudad del empleado:");
            ciudad = scanner.nextLine();

            System.out.println("Ingrese el estado del empleado:");
            estado = scanner.nextLine();

            System.out.println("Ingrese el cp del empleado:");
            cp = scanner.nextLong();
            scanner.nextLine();

            Direccion dir = new Direccion(calle, ciudad, estado, cp);
            Empleado e = new Empleado(nombre, apellido, edad, dir, telefonos);
            parser.agrgearEmpleado(e);
            System.out.println("Empleado agregado con exito");

        } catch (Exception e) {
            System.out.println("Error al intentar crear el empleado: " + e.getMessage());
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
        }
    }
    public static void mostrarEmpleados(){
        try {
            System.out.println("**LISTA DE EMPLEADOS**");
            empleados = parser.obtenerEmpleados();
            for (int i = 0; i < empleados.size(); i++) {
                System.out.println((i + 1) + " " + empleados.get(i).toString());
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void eliminarEmpleado(){
        int opcion;
        System.out.println("Empleados en lista");
        mostrarEmpleados();
        System.out.println("Que empleado deseas eliminar");
        opcion = scanner.nextInt();
        scanner.nextLine();
        try {
            if (opcion > 0 && opcion <= empleados.size()) {
                parser.eliminarEmpleado(empleados.get(opcion - 1));
                System.out.println("Empleado eliminado con éxito");
            } else {
                System.out.println("Opcion invalida");
            }
        }catch (Exception e){
            System.out.println("error al eliminar");
            System.out.println(e.getMessage());
        }

    }
    public static void main(String[] args) {

        int opcion = 0;
        while (opcion != 4) {
            System.out.println("1. Agregar empleado");
            System.out.println("2. Eliminar empleado");
            System.out.println("3. Mostrar empleados");
            System.out.println("4. Salir");
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
                switch (opcion) {
                    case 1:
                        agregarEmpleado();
                        break;
                    case 2:
                        eliminarEmpleado();
                        break;
                    case 3:
                        mostrarEmpleados();
                        break;
                    case 4:
                        System.out.println("Hasta luego");
                        break;
                    default:
                        System.out.println("Opcion no valida");
                        break;
                }
            }catch (Exception e){
                System.out.println("Error en el numero de opcion");
            }
        }
    }
}