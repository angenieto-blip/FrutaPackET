package cl.empresa.frutapackett.model;

public class Empleado {
    private int idEmpleado;
    private String rut;
    private String nombre;
    private String cargo;

    public Empleado(int idEmpleado, String rut, String nombre, String cargo) {
        this.idEmpleado = idEmpleado;
        setRut(rut);
        setNombre(nombre);
        setCargo(cargo);
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del empleado es obligatorio.");
        }
        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del empleado es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (!"Jefe de Packing".equals(cargo) && !"Operario".equals(cargo)) {
            throw new IllegalArgumentException("El cargo debe ser 'Jefe de Packing' u 'Operario'.");
        }
        this.cargo = cargo;
    }
}
