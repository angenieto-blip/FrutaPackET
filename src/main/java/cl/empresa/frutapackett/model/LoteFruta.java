package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public abstract class LoteFruta implements Exportable {
    private int idLote;
    private String codigoLote;
    private String variedad;
    private double kilosNetos;
    private String calibre;
    private LocalDate fechaCosecha;
    private String estado;
    private Agricultor agricultor;

    public LoteFruta(int idLote, String codigoLote, String variedad, double kilosNetos,
                     String calibre, LocalDate fechaCosecha, String estado, Agricultor agricultor) {
        this.idLote = idLote;
        setCodigoLote(codigoLote);
        setVariedad(variedad);
        setKilosNetos(kilosNetos);
        setCalibre(calibre);
        setFechaCosecha(fechaCosecha);
        setEstado(estado);
        setAgricultor(agricultor);
    }

    public abstract String getTipoFruta();
    public abstract double getTemperaturaIdeal();

    public boolean avanzarEstado() {
        if (EstadoLote.RECEPCIONADO.equals(this.estado)) {
            this.estado = EstadoLote.EN_PACKING;
            return true;
        } else if (EstadoLote.EN_PACKING.equals(this.estado)) {
            this.estado = EstadoLote.FRIGORIFICO;
            return true;
        } else if (EstadoLote.FRIGORIFICO.equals(this.estado)) {
            this.estado = EstadoLote.DESPACHADO;
            return true;
        }
        return false;
    }

    public int getIdLote() {
        return idLote;
    }

    public void setIdLote(int idLote) {
        this.idLote = idLote;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public void setCodigoLote(String codigoLote) {
        if (codigoLote == null || codigoLote.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del lote es obligatorio.");
        }
        this.codigoLote = codigoLote.trim().toUpperCase();
    }

    public String getVariedad() {
        return variedad;
    }

    public void setVariedad(String variedad) {
        if (variedad == null || variedad.trim().isEmpty()) {
            throw new IllegalArgumentException("La variedad es obligatoria.");
        }
        this.variedad = variedad.trim();
    }

    public double getKilosNetos() {
        return kilosNetos;
    }

    public void setKilosNetos(double kilosNetos) {
        if (kilosNetos <= 0) {
            throw new IllegalArgumentException("Los kilos netos deben ser mayores a 0.");
        }
        this.kilosNetos = kilosNetos;
    }

    public String getCalibre() {
        return calibre;
    }

    public void setCalibre(String calibre) {
        if (calibre == null || calibre.trim().isEmpty()) {
            throw new IllegalArgumentException("El calibre es obligatorio.");
        }
        this.calibre = calibre.trim();
    }

    public LocalDate getFechaCosecha() {
        return fechaCosecha;
    }

    public void setFechaCosecha(LocalDate fechaCosecha) {
        if (fechaCosecha == null || fechaCosecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de cosecha no puede ser futura.");
        }
        this.fechaCosecha = fechaCosecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            this.estado = EstadoLote.RECEPCIONADO;
        } else {
            this.estado = estado;
        }
    }

    public Agricultor getAgricultor() {
        return agricultor;
    }

    public void setAgricultor(Agricultor agricultor) {
        if (agricultor == null) {
            throw new IllegalArgumentException("El lote debe tener un agricultor asignado.");
        }
        this.agricultor = agricultor;
    }

    @Override
    public String generarEtiquetaDespacho() {
        return "LOTE: " + codigoLote + " | " + getTipoFruta() + " (" + variedad + ") | " +
                kilosNetos + " kg | Temp: " + getTemperaturaIdeal() + "°C | Productor: " + agricultor.getNombre();
    }
}
