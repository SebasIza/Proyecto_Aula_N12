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
        Document doc = new Document(PageSize.A4, 30, 30, 30, 30);
        try {
            PdfWriter.getInstance(doc, new FileOutputStream("Cotizacion_" + c.getIdCotizacion() + ".pdf"));
            doc.open();

            // Encabezado
            doc.add(new Paragraph("COTIZACIÓN DE VIAJE #" + c.getIdCotizacion(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
            doc.add(new Paragraph("Cliente: " + cliente + " | Destino: " + destino + " (" + pais + ")"));
            doc.add(new Paragraph("Fechas: " + c.getFechaSalida() + " al " + c.getFechaRegreso() + " (" + c.getDias() + " días)\n\n"));

            // Tabla de detalles
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.addCell("Día");
            tabla.addCell("Actividad");
            tabla.addCell("Personas");
            tabla.addCell("Subtotal");

            if (c.getDetalle() != null) {
                for (DetalleCotizacion d : c.getDetalle()) {
                    tabla.addCell("Día " + d.getDia());
                    tabla.addCell(d.getActividad() != null ? d.getActividad().getNombreAct() : "Actividad");
                    tabla.addCell(String.valueOf(d.getCantidadPersona()));
                    tabla.addCell("$" + String.format("%.2f", d.calcularSubtotalFila()));
                }
            }
            doc.add(tabla);

            // Totales
            doc.add(new Paragraph("\nSubtotal: $" + String.format("%.2f", c.calcularSubtotal())));
            doc.add(new Paragraph("Extra Paquete: $" + String.format("%.2f", c.calcularExtraPaquete())));
            doc.add(new Paragraph("TOTAL: $" + String.format("%.2f", c.calcularTotal(true))));

            doc.close();
            JOptionPane.showMessageDialog(null, "PDF generado con éxito.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al crear PDF: " + e.getMessage());
        }
    }
}
