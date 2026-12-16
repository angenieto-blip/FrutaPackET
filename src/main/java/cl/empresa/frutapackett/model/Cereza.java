package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Cereza extends LoteFruta {
    private double brixCereza;
    private String embalajeCereza;

    public Cereza(String codigoLote, LocalDate fechaIngreso, Agricultor agricultor,
                  double pesoKg, String calibre, String estado, boolean certificadoSag,
                  double brixCereza, String embalajeCereza) {
        super(codigoLote, fechaIngreso, agricultor, pesoKg, calibre, estado, certificadoSag);
        setBrixCereza(brixCereza);
        setEmbalajeCereza(embalajeCereza);
    }

    public double getBrixCereza() {
        return brixCereza;
    }

    public void setBrixCereza(double brixCereza) {
        if (brixCereza <= 0) {
            throw new IllegalArgumentException("Los grados Brix deben ser mayores a 0.");
        }
        this.brixCereza = brixCereza;
    }

    public String getEmbalajeCereza() {
        return embalajeCereza;
    }

    public void setEmbalajeCereza(String embalajeCereza) {
        if (embalajeCereza == null || embalajeCereza.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de embalaje de cereza es obligatorio.");
        }
        this.embalajeCereza = embalajeCereza.trim();
    }

    @Override
    public int getIdTipo() {
        return 3;
    }

    @Override
    public String getTipoFruta() {
        return "Cereza";
    }

    @Override
    public double getTemperaturaIdeal() {
        return 0.0;
    }

    @Override
    public double calcularCostoPacking() {
        double tarifa = "Aéreo".equalsIgnoreCase(embalajeCereza) ? 500.0 : 420.0;
        return getPesoKg() * tarifa;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return isCertificadoSag() && brixCereza >= 17.0 && !"M".equals(getCalibre());
    }
}