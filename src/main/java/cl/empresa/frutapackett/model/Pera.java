package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Pera extends LoteFruta {
    private double firmezaPera;
    private boolean atmosferaPera;

    public Pera(String codigoLote, LocalDate fechaIngreso, Agricultor agricultor,
                double pesoKg, String calibre, String estado, boolean certificadoSag,
                double firmezaPera, boolean atmosferaPera) {
        super(codigoLote, fechaIngreso, agricultor, pesoKg, calibre, estado, certificadoSag);
        setFirmezaPera(firmezaPera);
        this.atmosferaPera = atmosferaPera;
    }

    public double getFirmezaPera() {
        return firmezaPera;
    }

    public void setFirmezaPera(double firmezaPera) {
        if (firmezaPera <= 0) {
            throw new IllegalArgumentException("La firmeza de la pera debe ser mayor a 0.");
        }
        this.firmezaPera = firmezaPera;
    }

    public boolean isAtmosferaPera() {
        return atmosferaPera;
    }

    public void setAtmosferaPera(boolean atmosferaPera) {
        this.atmosferaPera = atmosferaPera;
    }

    @Override
    public int getIdTipo() {
        return 2;
    }

    @Override
    public String getTipoFruta() {
        return "Pera";
    }

    @Override
    public double getTemperaturaIdeal() {
        return -0.5;
    }

    @Override
    public double calcularCostoPacking() {
        double tarifa = atmosferaPera ? 240.0 : 200.0;
        return getPesoKg() * tarifa;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return isCertificadoSag() && firmezaPera >= 12.0;
    }
}