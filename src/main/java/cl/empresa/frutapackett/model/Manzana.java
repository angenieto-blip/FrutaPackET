package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Manzana extends LoteFruta {
    private boolean encerada;

    public Manzana(int idLote, String codigoLote, String variedad, double kilosNetos,
                   String calibre, LocalDate fechaCosecha, String estado,
                   Agricultor agricultor, boolean encerada) {
        super(idLote, codigoLote, variedad, kilosNetos, calibre, fechaCosecha, estado, agricultor);
        this.encerada = encerada;
    }

    public boolean isEncerada() {
        return encerada;
    }

    public void setEncerada(boolean encerada) {
        this.encerada = encerada;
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
        double tarifaPorKilo = 180.0;
        if (encerada) {
            tarifaPorKilo = 220.0;
        }
        return getKilosNetos() * tarifaPorKilo;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return getKilosNetos() >= 200.0 && !getCalibre().equalsIgnoreCase("Descarte");
    }
}
