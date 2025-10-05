package org.example.modelo;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Empleado {
    private String nombre;
    private String apellido;
    private int edad;
    private Direccion dir;
    private List<Telefono> telefonos;
    private UUID id;

    public Empleado(String nombre, String apellido, int edad, Direccion dir, List<Telefono> telefonos) {
        this(UUID.randomUUID(), nombre, apellido, edad, dir, telefonos);
    }
    public Empleado(UUID id, String nombre, String apellido, int edad, Direccion dir, List<Telefono> telefonos) {
        this.id = id; // Asigna el ID que se le pasa, NO genera uno nuevo
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.dir = dir;
        this.telefonos = telefonos;
    }

    public Empleado() {
        this.id = UUID.randomUUID();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Direccion getDir() {
        return dir;
    }

    public void setDir(Direccion dir) {
        this.dir = dir;
    }

    public List<Telefono> getTelefonos() {
        return telefonos;
    }

    public void setTelefonos(List<Telefono> telefonos) {
        this.telefonos = telefonos;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Empleado" +
                "\n ID: " + id + "\'" +
                "\nnombre='" + nombre + '\'' +
                "\napellido='" + apellido + '\'' +
                "\nedad=" + edad + dir + telefonos;
    }
}
