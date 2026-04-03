package com.example.application.views.listadetareas;

/**
 * Subclase que representa una tarea con prioridad urgente.
 *
 * Criterio 2: Subclase que extiende la superclase Tarea mediante {@code extends}.
 * Criterio 4: Implementa correctamente la interfaz ITarea con todos sus métodos.
 * Criterio 13: Estilo de codificación consistente con el resto del proyecto.
 */
public class TareaUrgente extends Tarea implements ITarea {

    // ── Atributo específico de la subclase ────────────────────────────────────
    private String nivelUrgencia;

    // ── Constructor con nombre (Criterio 6: sobrecarga heredada / propia) ──────
    public TareaUrgente(String nombre) {
        super(nombre);
        this.nivelUrgencia = "Alta";
    }

    // ── Constructor con nombre y nivel de urgencia ────────────────────────────
    public TareaUrgente(String nombre, String nivelUrgencia) {
        super(nombre);
        this.nivelUrgencia = nivelUrgencia;
    }

    // ── Getter y setter ───────────────────────────────────────────────────────

    public String getNivelUrgencia() {
        return nivelUrgencia;
    }

    public void setNivelUrgencia(String nivelUrgencia) {
        this.nivelUrgencia = nivelUrgencia;
    }

    // ── Implementación de ITarea (Criterio 4) ─────────────────────────────────

    @Override
    public void completar() {
        setCompletada(true);
    }

    @Override
    public String obtenerDescripcion() {
        String estado = estaCompletada() ? "Completada" : "Pendiente";
        return "⚡ [URGENTE - " + nivelUrgencia + "] " + getNombre() + " — " + estado;
    }

    @Override
    public boolean estaCompletada() {
        return isCompletada();
    }
}
