/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import javax.swing.JOptionPane;
import modelo.Cotizacion;
import modelo.DetalleCotizacion;

public class GenerarPDF {

    public static void generar(Cotizacion c, String cliente, String destino, String pais) {
        //Crea el documento PDF con tamaño A4 y márgenes de 30px
        Document doc = new Document(PageSize.A4, 30, 30, 30, 30);
        try {
            //Define la ruta y nombre del archivo generado usando la ID de la cotización
            PdfWriter.getInstance(doc, new FileOutputStream("Cotizacion_" + c.getIdCotizacion() + ".pdf"));
            doc.open();// Abre el documento para permitir la escritura de elementos

            //Encabezado: Título, cliente, país, destino y rango de fechas
            doc.add(new Paragraph("COTIZACIÓN DE VIAJE #" + c.getIdCotizacion(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
            doc.add(new Paragraph("Cliente: " + cliente + " | Destino: " + destino + " (" + pais + ")"));
            doc.add(new Paragraph("Fechas: " + c.getFechaSalida() + " al " + c.getFechaRegreso() + " (" + c.getDias() + " días)\n\n"));

            //Detalles: Construye la tabla con 4 columnas para el detalle cotizacion
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);// Ajusta el ancho al 100% de la página
            tabla.addCell("Día");
            tabla.addCell("Actividad");
            tabla.addCell("Personas");
            tabla.addCell("Subtotal");

            // Recorre la lista de detalles y crea las celdas correspondientes
            if (c.getDetalle() != null) {
                for (DetalleCotizacion d : c.getDetalle()) {
                    tabla.addCell("Día " + d.getDia());
                    tabla.addCell(d.getActividad() != null ? d.getActividad().getNombreAct() : "Actividad");
                    tabla.addCell(String.valueOf(d.getCantidadPersona()));
                    tabla.addCell("$" + String.format("%.2f", d.calcularSubtotalFila()));
                }
            }
            doc.add(tabla);// Inserta la tabla terminada en el PDF

            //Totales: Muestra el Subtotal, el cobro extra de Paquete, total final, IVA
            doc.add(new Paragraph("\nSubtotal: $" + String.format("%.2f", c.calcularSubtotal())));
            doc.add(new Paragraph("Extra Paquete: $" + String.format("%.2f", c.calcularExtraPaquete())));
            doc.add(new Paragraph("TOTAL: $" + String.format("%.2f", c.calcularTotal(true))));

            doc.close();// Cierra el documento escribiendo los datos en disco
            JOptionPane.showMessageDialog(null, "PDF generado con éxito.");
        } catch (Exception e) {
            // Captura errores de archivo o de la librería iText
            JOptionPane.showMessageDialog(null, "Error al crear PDF: " + e.getMessage());
        }
    }
}
