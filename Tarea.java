public class Tarea {
    private int id;
    private String titulo;
    private String prioridad;
    private boolean completada;

    public Tarea(int id, String titulo, String prioridad) {
        this.id = id;
        this.titulo = titulo;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void marcarCompletada() {
        this.completada = true;
    }

    @Override
    public String toString() {
        String estado = completada ? "[COMPLETADA]" : "[PENDIENTE]";
        return id + ". " + estado + " " + titulo + " (Prioridad: " + prioridad + ")";
    }
}