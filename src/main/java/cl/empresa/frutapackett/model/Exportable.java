package cl.empresa.frutapackett.model;

public interface Exportable {
    double calcularCostoPacking();
    boolean cumpleRequisitosExportacion();
    String generarEtiquetaDespacho();
}
