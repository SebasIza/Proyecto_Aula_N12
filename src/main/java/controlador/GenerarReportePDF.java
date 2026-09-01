/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.image.BufferedImage;
import java.io.FileOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import org.jfree.chart.JFreeChart;

/**
 *
 * @author sebaa
 */
public class GenerarReportePDF {

    public static void generar(ArrayList<String[]> datos, JFreeChart grafico, String nombreArchivo) {
        Document doc = new Document(PageSize.A4, 30, 30, 30, 30);
        try {
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(nombreArchivo));
            doc.open();

            // Título principal
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph titulo = new Paragraph("Reporte General de Cotizaciones", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            doc.add(titulo);
            doc.add(new Paragraph("\n"));

            // Tabla de datos (4 Columnas)
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.addCell("Cliente");
            tabla.addCell("Cédula");
            tabla.addCell("Destino");
            tabla.addCell("Total ($)");

            for (String[] fila : datos) {
                tabla.addCell(fila[0]); // Cliente
                tabla.addCell(fila[1]); // Cédula
                tabla.addCell(fila[2]); // Destino
                tabla.addCell("$" + String.format("%.2f", Double.parseDouble(fila[3]))); // Total
            }
            doc.add(tabla);
            doc.add(new Paragraph("\n"));

            // Insertar la imagen del gráfico JFreeChart en el PDF
            if (grafico != null) {
                java.awt.image.BufferedImage img = grafico.createBufferedImage(500, 280);
                Image pdfImg = Image.getInstance(writer, img, 1.0f);
                pdfImg.setAlignment(Element.ALIGN_CENTER);
                doc.add(pdfImg);
            }

            doc.close();
            JOptionPane.showMessageDialog(null, "Reporte PDF generado exitosamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar el PDF del reporte: " + e.getMessage());
        }
    }
}
