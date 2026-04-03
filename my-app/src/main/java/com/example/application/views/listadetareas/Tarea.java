package com.example.application.views.listadetareas;

/**
 * Superclase que representa una tarea básica en la lista de tareas.
 * Criterio 2:  Superclase de la jerarquía de herencia.
 * Criterio 5:  Sobrecarga de métodos (mostrarInfo con distintos parámetros).
 * Criterio 6:  Sobrecarga de constructores (con y sin descripción).
 * Criterio 7:  Métodos bien definidos con tipos de retorno y nombres descriptivos.
 * Criterio 8:  Los constructores inicializan adecuadamente todos los atributos.
 * Criterio 10: Encapsulamiento mediante atributos privados y métodos públicos/protegidos.
 * Criterio 11: Estructura organizada y legible.
 */
public class Tarea {

    private String nombre;
    private String descripcion;
    private boolean completada;
    private static int contadorId = 0;
    private final int id;

    public Tarea(String nombre) {
        this.id = ++contadorId;
        this.nombre = nombre;
        this.descripcion = "";
        this.completada = false;
    }

    public Tarea(String nombre, String descripcion) {
        this.id = ++contadorId;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.completada = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public boolean isCompletada() { return completada; }
    protected void setCompletada(boolean completada) { this.completada = completada; }

    public void marcarCompletada() { 
        this.completada = true; 
    }

    // ── SOBRECARGA MÉTODOS (Criterio 5) ───────────────────────────────────────
    public String mostrarInfo() {
        return "[#" + id + "] " + nombre;
    }

    public String mostrarInfo(String prefijo) {
        return prefijo + " " + mostrarInfo();
    }

    /**
     * ¡CHULITO CUANDO ESTÁ COMPLETADA!
     */
public String mostrarInfo(String prefijo, boolean incluirEstado) {
    String base = mostrarInfo(prefijo);
    if (incluirEstado) {
        base += (completada ? " ✓" : " ○");  
    }
    return base;
}

    @Override
    public String toString() {
        return mostrarInfo();
    }
}