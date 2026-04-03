package com.example.application.views.listadetareas;

/**
 * Interfaz que define el contrato básico para cualquier tipo de tarea.
 * Criterio 3: Se ha declarado al menos una interfaz en el proyecto.
 */
public interface ITarea {

    /**
     * Marca la tarea como completada.
     */
    void completar();

    /**
     * Retorna una descripción de la tarea con su estado actual.
     *
     * @return String con la descripción formateada de la tarea.
     */
    String obtenerDescripcion();

    /**
     * Indica si la tarea está completada.
     *
     * @return true si la tarea está completada, false en caso contrario.
     */
    boolean estaCompletada();
}
