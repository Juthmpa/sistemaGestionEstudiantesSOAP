package com.judith.gestionestudiante.modelos;

/*
 * Autor: Judith Piedra
 * Fecha: 30/11/2025
 * Descripción: Esta clase denominada Estudiantes,
 * contiene los atributos, contructor vacío y con parámetros
 * y los métodos getters y setters
 */

public class Estudiantes {
    private Long idEstudiante;
    private String nombre, apellido, correo, direccion, telefono;
    private Notas notas;

    // Constructor sin parámetros
    public Estudiantes(){}

    /* Constructor con parámetros
     * @param idEstudiante parámetro que codifica cada estudiante
     * @param nombre parámetro que contiene el nombre del estudiante
     * @param apellido parámetro que contiene el apellido del estudiante
     * @param correo parámetro que contiene el correo electrónico del estudiante
     * @param direccion parámetro que contiene la dirección del estudiante
     * @param telefono parámetro que contiene el número de teléfono del estudiante
     */
    public Estudiantes(Long idEstudiante, String nombre, String apellido,
                       String correo, String direccion, String telefono) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Getters y setters
    public Long getIdEstudiante() { return idEstudiante;}
    public void setIdEstudiante(Long idEstudiante) {this.idEstudiante = idEstudiante;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}

    public String getApellido() {return apellido;}
    public void setApellido(String apellido) {this.apellido = apellido;}

    public String getCorreo() {return correo;}
    public void setCorreo(String correo) {}

    public String getDireccion() {return direccion;}
    public void setDireccion(String direccion) {this.direccion = direccion;}

    public String getTelefono() {return telefono;}
    public void setTelefono(String telefono) {this.telefono = telefono;}

    public Notas getNotas() {return notas;}
    public void setNotas(Notas notas) {this.notas = notas;}
}