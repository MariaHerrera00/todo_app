package com.example.application.views.listadetareas;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.vaadin.lineawesome.LineAwesomeIconUrl;

import java.util.ArrayList;
import java.util.List;


/**
 * Vista principal de la lista de tareas implementada con Vaadin.
 *
 * Criterio 9:  Lógica de negocio funcional y coherente.
 * Criterio 12: Interfaz de usuario implementada con Vaadin.
 * Criterio 13: Estilo de codificación consistente y buenas prácticas.
 */
@PageTitle("Lista de Tareas")
@Route("")
@Menu(order = 0, icon = LineAwesomeIconUrl.CHECK_SQUARE)
public class ListaDeTareasView extends VerticalLayout {

    // ── Estado de la aplicación ───────────────────────────────────────────────
    private final List<Tarea> tareas = new ArrayList<>();
    private VerticalLayout contenedorTareas;

    // ── Constructor principal ─────────────────────────────────────────────────
    public ListaDeTareasView() {
        setSpacing(true);
        setPadding(true);
        setWidth("600px");
        getStyle().set("margin", "0 auto");

        H2 titulo = new H2("Lista de Tareas");
        add(titulo);
        add(crearFormularioNuevaTarea());

        contenedorTareas = new VerticalLayout();
        contenedorTareas.setSpacing(true);
        contenedorTareas.setPadding(false);
        add(contenedorTareas);

        // Tareas de ejemplo al iniciar
        agregarTarea(new Tarea("Estudiar para el examen", "Repasar capitulos 3 y 4"));
        agregarTarea(new TareaUrgente("Entregar proyecto final", "Alta"));
        agregarTarea(new Tarea("Comprar materiales"));
    }

    // ── Formulario de nueva tarea ─────────────────────────────────────────────

    /**
     * Crea el formulario para agregar nuevas tareas.
     *
     * @return HorizontalLayout con los campos y boton de agregar.
     */
    private HorizontalLayout crearFormularioNuevaTarea() {
        TextField campoNombre = new TextField();
        campoNombre.setPlaceholder("Nombre de la tarea...");
        campoNombre.setWidth("250px");

        Select<String> tipoSelect = new Select<>();
        tipoSelect.setItems("Normal", "Urgente");
        tipoSelect.setValue("Normal");
        tipoSelect.setWidth("130px");

        Button btnAgregar = new Button("Agregar");
        btnAgregar.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        btnAgregar.addClickListener(e -> {
            String nombre = campoNombre.getValue().trim();
            if (nombre.isEmpty()) {
                Notification notif = Notification.show("Escribe el nombre de la tarea.");
                notif.addThemeVariants(NotificationVariant.LUMO_WARNING);
                return;
            }
            Tarea nuevaTarea = "Urgente".equals(tipoSelect.getValue())
                    ? new TareaUrgente(nombre)
                    : new Tarea(nombre);
            agregarTarea(nuevaTarea);
            campoNombre.clear();
            campoNombre.focus();
        });

        HorizontalLayout formulario = new HorizontalLayout(campoNombre, tipoSelect, btnAgregar);
        formulario.setAlignItems(Alignment.BASELINE);
        return formulario;
    }

    // ── Logica de negocio ─────────────────────────────────────────────────────

    /**
     * Agrega una tarea a la lista y actualiza la vista.
     *
     * @param tarea Objeto Tarea (o TareaUrgente) a agregar.
     */
    private void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        contenedorTareas.add(crearFilaTarea(tarea));
    }

    /**
     * Elimina una tarea de la lista y reconstruye la vista.
     *
     * @param tarea Tarea a eliminar.
     */
    private void eliminarTarea(Tarea tarea) {
        tareas.remove(tarea);
        refrescarContenedor();
    }

    /**
     * Reconstruye el contenedor visual con las tareas actuales.
     */
    private void refrescarContenedor() {
        contenedorTareas.removeAll();
        for (Tarea t : tareas) {
            contenedorTareas.add(crearFilaTarea(t));
        }
    }

    // ── Construccion de filas de tarea ────────────────────────────────────────

    /**
     * Crea una fila visual para representar una tarea en pantalla.
     *
     * @param tarea Tarea a representar.
     * @return HorizontalLayout con todos los controles de la fila.
     */
    private HorizontalLayout crearFilaTarea(Tarea tarea) {
        Checkbox check = new Checkbox();
        check.setValue(tarea.isCompletada());

        Span etiquetaNombre = construirEtiquetaNombre(tarea);
        actualizarEstiloEtiqueta(etiquetaNombre, tarea.isCompletada(), tarea);

        // ✅ CAMBIO 1: Listener simplificado y correcto
        check.addValueChangeListener(e -> {
            tarea.setCompletada(e.getValue());
            if (e.getValue() && tarea instanceof TareaUrgente tareaUrgente) {
                tareaUrgente.completar();
            }
            actualizarEstiloEtiqueta(etiquetaNombre, tarea.isCompletada(), tarea);
        });

        Button btnEliminar = new Button("X");
        btnEliminar.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ERROR);
        btnEliminar.addClickListener(e -> eliminarTarea(tarea));

        HorizontalLayout fila = new HorizontalLayout(check, etiquetaNombre, btnEliminar);
        fila.setAlignItems(Alignment.CENTER);
        fila.setWidthFull();
        fila.getStyle()
                .set("border", "1px solid var(--lumo-contrast-10pct)")
                .set("border-radius", "8px")
                .set("padding", "8px 12px");
        return fila;
    }

    /**
     * Construye la etiqueta de texto de una tarea.
     * Usa obtenerDescripcion() de TareaUrgente si aplica.
     *
     * @param tarea Tarea de la que se extrae el texto.
     * @return Span con el texto correspondiente.
     */
    private Span construirEtiquetaNombre(Tarea tarea) {
        String texto;
        if (tarea instanceof TareaUrgente tareaUrgente) {
            texto = tareaUrgente.obtenerDescripcion();
        } else {
            // Uso de mostrarInfo sobrecargado (Criterio 5)
            texto = tarea.mostrarInfo("[Tarea]", true);
        }
        Span span = new Span(texto);
        span.getStyle().set("flex-grow", "1");
        return span;
    }

    /**
     * CAMBIO 2: MÉTODO CORREGIDO - Actualiza TEXTO + estilo
     * Aplica o quita el estilo tachado sobre una etiqueta según el estado.
     */
    private void actualizarEstiloEtiqueta(Span etiqueta, boolean completada, Tarea tarea) {
        // PRIMERO: Actualizar el TEXTO con el estado correcto (✓/○)
        String textoActualizado;
        if (tarea instanceof TareaUrgente tareaUrgente) {
            textoActualizado = tareaUrgente.obtenerDescripcion();
        } else {
            textoActualizado = tarea.mostrarInfo("[Tarea]", true); // ← Chulito aquí
        }
        etiqueta.setText(textoActualizado); // ← ¡ESTO ES LA CLAVE!
        
        // DESPUÉS: Aplicar estilo visual
        if (completada) {
            etiqueta.getStyle()
                    .set("text-decoration", "line-through")
                    .set("color", "var(--lumo-secondary-text-color)");
        } else {
            etiqueta.getStyle()
                    .remove("text-decoration")
                    .remove("color");
        }
    }
}