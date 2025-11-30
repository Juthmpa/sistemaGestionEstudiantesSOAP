package com.judith.gestionestudiante.modelos;
/*
 * Autor: Judith Piedra
 * Fecha: 30/11/2025
 * Descripción: Esta clase denominada Notas,
 * contiene los atributos, contructor vacío y con parámetros
 * y los métodos getters y setters
 */
public class Notas {
    private Long idEstudiante;
    private double nota1, nota2, nota3, examen, promedio;
    private String estado;

    // Constructor vacío
    public Notas(){}

    /* Constructor con parámetros
     * @param idEstudiante parámetro que codifica cada estudiante
     * @param nota1 que contiene la nota del primer parcial
     * @param nota2 que contiene la nota del segundo parcial
     * @param nota3 que contiene la nota del tercer parcial
     * @param examen parámetro que contiene la nota del examen
     * @param promedio parámetro que contiene el promedio de las notas
     * @param estado parámetro que contiene las opciones si aprueba, supletorio o reprueba
     */
    public Notas(Long idEstudiante, double nota1, double nota2,
                 double nota3, double examen, double promedio,
                 String estado) {
        this.idEstudiante = idEstudiante;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
        this.examen = examen;
        this.promedio = promedio;
        this.estado = estado;
    }

    public Long getIdEstudiante() {return idEstudiante;}
    public void setIdEstudiante(Long idEstudiante) {this.idEstudiante = idEstudiante;}

    public double getNota1() {return nota1;}
    public void setNota1(double nota1) {this.nota1 = nota1;}

    public double getNota2() {return nota2;}
    public void setNota2(double nota2) {this.nota2 = nota2;}

    public double getNota3() {return nota3;}
    public void setNota3(double nota3) {this.nota3 = nota3;}

    public double getExamen() {return examen;}
    public void setExamen(double examen) {this.examen = examen;}

    public double getPromedio() {return promedio;}
    public void setPromedio(double promedio) {this.promedio = promedio;}

    public String getEstado() {return estado;}
    public void setEstado(String estado) {this.estado = estado;}
}
