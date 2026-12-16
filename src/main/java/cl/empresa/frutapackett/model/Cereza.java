package cl.empresa.frutapackett.model;

import java.time.LocalDate;

public class Cereza extends LoteFruta {
    private double gradosBrix;

    public Cereza(int idLote, String codigoLote, String variedad, double kilosNetos,
                  String calibre, LocalDate fechaCosecha, String estado,
                  Agricultor agricultor, double gradosBrix) {
        super(idLote, codigoLote, variedad, kilosNetos, calibre, fechaCosecha, estado, agricultor);
        setGradosBrix(gradosBrix);
    }

    public double getGradosBrix() {
        return gradosBrix;
    }

    public void setGradosBrix(double gradosBrix) {
        if (gradosBrix <= 0) {
            throw new IllegalArgumentException("Los grados Brix deben ser mayores a 0.");
        }
        this.gradosBrix = gradosBrix;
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
        return getKilosNetos() * 450.0;
    }

    @Override
    public boolean cumpleRequisitosExportacion() {
        return gradosBrix >= 17.0 && !getCalibre().equalsIgnoreCase("L");
    }
}
