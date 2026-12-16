package cl.empresa.frutapackett.model;

public class Agricultor {
    private int idAgricultor;
    private String rut;
    private String nombre;
    private String comuna;
    private String telefono;

    public Agricultor(int idAgricultor, String rut, String nombre, String comuna, String telefono) {
        this.idAgricultor = idAgricultor;
        setRut(rut);
        setNombre(nombre);
        setComuna(comuna);
        setTelefono(telefono);
    }

    public int getIdAgricultor() {
        return idAgricultor;
    }

    public void setIdAgricultor(int idAgricultor) {
        this.idAgricultor = idAgricultor;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del agricultor es obligatorio.");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del agricultor es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        if (comuna == null || comuna.trim().isEmpty()) {
            throw new IllegalArgumentException("La comuna es obligatoria.");
        }
        this.comuna = comuna.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener 9 dígitos.");
        }
        this.telefono = telefono.trim();
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}