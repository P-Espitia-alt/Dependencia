public class Reporte {
    private String contenido;

    public Reporte(String contenido) {
        this.contenido = contenido;
    }


    public void generar(ServicioImpresion impresora) {
        impresora.imprimir(contenido);
    }
}
