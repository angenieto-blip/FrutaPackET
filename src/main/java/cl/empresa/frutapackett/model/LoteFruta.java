package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public abstract class LoteFruta implements Exportable {
    private String codigoLote;
    private LocalDate fechaIngreso;
    private Agricultor agricultor;
    private double pesoKg;
    private String calibre;
    private String estado;
    private boolean certificadoSag;

    public LoteFruta(String codigoLote, LocalDate fechaIngreso, Agricultor agricultor,
                     double pesoKg, String calibre, String estado, boolean certificadoSag) {
        setCodigoLote(codigoLote);
        setFechaIngreso(fechaIngreso);
        setAgricultor(agricultor);
        setPesoKg(pesoKg);
        setCalibre(calibre);
        setEstado(estado);
        this.certificadoSag = certificadoSag;
    }

    public abstract int getIdTipo();
    public abstract String getTipoFruta();
    public abstract double getTemperaturaIdeal();

    public boolean avanzarEstado() {
        if (EstadoLote.RECEPCIONADO.equalsIgnoreCase(this.estado)) {
            this.estado = EstadoLote.EN_PACKING;
            return true;
        } else if (EstadoLote.EN_PACKING.equalsIgnoreCase(this.estado)) {
            this.estado = EstadoLote.FRIGORIFICO;
            return true;
        } else if (EstadoLote.FRIGORIFICO.equalsIgnoreCase(this.estado)) {
            this.estado = EstadoLote.DESPACHADO;
            return true;
        }
        return false;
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

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso == null || fechaIngreso.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser futura.");
        }
        this.fechaIngreso = fechaIngreso;
    }

    public Agricultor getAgricultor() {
        return agricultor;
    }

    public void setAgricultor(Agricultor agricultor) {
        if (agricultor == null) {
            throw new IllegalArgumentException("Debe seleccionar un agricultor.");
        }
        this.agricultor = agricultor;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg < 50 || pesoKg > 25000) {
            throw new IllegalArgumentException("El peso debe estar entre 50 y 25.000 kg.");
        }
        this.pesoKg = pesoKg;
    }

    public String getCalibre() {
        return calibre;
    }

    public void setCalibre(String calibre) {
        if (!"XL".equals(calibre) && !"L".equals(calibre) && !"M".equals(calibre)) {
            throw new IllegalArgumentException("El calibre debe ser XL, L o M.");
        }
        this.calibre = calibre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            this.estado = EstadoLote.RECEPCIONADO;
        } else {
            this.estado = estado.toUpperCase();
        }
    }

    public boolean isCertificadoSag() {
        return certificadoSag;
    }

    public void setCertificadoSag(boolean certificadoSag) {
        this.certificadoSag = certificadoSag;
    }

    @Override
    public String generarEtiquetaDespacho() {
        return "LOTE: " + codigoLote + " | " + getTipoFruta() + " | Calibre: " + calibre +
                " | " + pesoKg + " kg | SAG: " + (certificadoSag ? "Sí" : "No") +
                " | Temp: " + getTemperaturaIdeal() + "°C | Productor: " + agricultor.getNombre();
    }
}