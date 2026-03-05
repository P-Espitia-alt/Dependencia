public class Main {
    public static void main(String[] args) {
        Reporte reporte = new Reporte("Informe financiero 2026");
        ServicioImpresion impresora = new ServicioImpresion();

        reporte.generar(impresora);
    }
}