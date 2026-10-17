package taller2;

public class Participante {
    private String nombre;

    public Participante(String nombre) {
        setNombre(nombre);
    }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombre = nombre.trim();
    }
}
