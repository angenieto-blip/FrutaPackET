package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Pera extends LoteFruta {
    private double firmezaLibras;

    public Pera(int idLote, String codigoLote, String variedad, double kilosNetos,
                String calibre, LocalDate fechaCosecha, String estado,
                Agricultor agricultor, double firmezaLibras) {
        super(idLote, codigoLote, variedad, kilosNetos, calibre, fechaCosecha, estado, agricultor);
        setFirmezaLibras(firmezaLibras);
    }

    public double getFirmezaLibras() {
        return firmezaLibras;
    }

    public void setFirmezaLibras(double firmezaLibras) {
        if (firmezaLibras <= 0) {
            throw new IllegalArgumentException("La firmeza en libras debe ser mayor a 0.");
        }
        this.firmezaLibras = firmezaLibras;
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
        return getKilosNetos() * 200.0;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return firmezaLibras >= 12.0 && getKilosNetos() >= 150.0;
    }
}
