package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Manzana extends LoteFruta {
    private String variedadManzana;
    private boolean enceradoManzana;

    public Manzana(String codigoLote, LocalDate fechaIngreso, Agricultor agricultor,
                   double pesoKg, String calibre, String estado, boolean certificadoSag,
                   String variedadManzana, boolean enceradoManzana) {
        super(codigoLote, fechaIngreso, agricultor, pesoKg, calibre, estado, certificadoSag);
        setVariedadManzana(variedadManzana);
        this.enceradoManzana = enceradoManzana;
    }

    public String getVariedadManzana() {
        return variedadManzana;
    }

    public void setVariedadManzana(String variedadManzana) {
        if (variedadManzana == null || variedadManzana.trim().isEmpty()) {
            throw new IllegalArgumentException("La variedad de manzana es obligatoria.");
        }
        this.variedadManzana = variedadManzana.trim();
    }

    public boolean isEnceradoManzana() {
        return enceradoManzana;
    }

    public void setEnceradoManzana(boolean enceradoManzana) {
        this.enceradoManzana = enceradoManzana;
    }

    @Override
    public int getIdTipo() {
        return 1;
    }

    @Override
    public String getTipoFruta() {
        return "Manzana";
    }

    @Override
    public double getTemperaturaIdeal() {
        return 0.5;
    }

    @Override
    public double calcularCostoPacking() {
        double tarifa = enceradoManzana ? 220.0 : 180.0;
        return getPesoKg() * tarifa;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return isCertificadoSag() && getPesoKg() >= 200.0;
    }
}