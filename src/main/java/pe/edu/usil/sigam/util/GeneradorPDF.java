package pe.edu.usil.sigam.util;

import java.io.ByteArrayOutputStream; 

import java.nio.charset.StandardCharsets; 

import java.util.ArrayList; 

import java.util.List; 

  

/** Genera un PDF de una página con líneas de texto (referencias y reportes, RNF19). */ 

public final class GeneradorPDF { 

    private GeneradorPDF() { } 

  

    public static byte[] generar(String titulo, List<String> lineas) { 

        StringBuilder txt = new StringBuilder("BT /F1 14 Tf 50 790 Td (" + esc(titulo) + ") Tj ET\n"); 

        int y = 760; 

        for (String l : lineas) { 

            txt.append("BT /F1 10 Tf 50 ").append(y).append(" Td (").append(esc(l)).append(") Tj ET\n"); 

            y -= 16; 

        } 

        String contenido = txt.toString(); 

        List<String> objs = new ArrayList<>(); 

        objs.add("<< /Type /Catalog /Pages 2 0 R >>"); 

        objs.add("<< /Type /Pages /Kids [3 0 R] /Count 1 >>"); 

        objs.add("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] " 

               + "/Resources << /Font << /F1 5 0 R >> >> /Contents 4 0 R >>"); 

        objs.add("<< /Length " + contenido.getBytes(StandardCharsets.ISO_8859_1).length 

               + " >>\nstream\n" + contenido + "endstream"); 

        objs.add("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>"); 

  

        ByteArrayOutputStream out = new ByteArrayOutputStream(); 

        StringBuilder pdf = new StringBuilder("%PDF-1.4\n"); 

        List<Integer> offsets = new ArrayList<>(); 

        for (int i = 0; i < objs.size(); i++) { 

            offsets.add(pdf.toString().getBytes(StandardCharsets.ISO_8859_1).length); 

            pdf.append(i + 1).append(" 0 obj\n").append(objs.get(i)).append("\nendobj\n"); 

        } 

        int xref = pdf.toString().getBytes(StandardCharsets.ISO_8859_1).length; 

        pdf.append("xref\n0 ").append(objs.size() + 1).append("\n0000000000 65535 f \n"); 

        for (int off : offsets) pdf.append(String.format("%010d 00000 n \n", off)); 

        pdf.append("trailer\n<< /Size ").append(objs.size() + 1) 

           .append(" /Root 1 0 R >>\nstartxref\n").append(xref).append("\n%%EOF"); 

        out.writeBytes(pdf.toString().getBytes(StandardCharsets.ISO_8859_1)); 

        return out.toByteArray(); 

    } 

  

    private static String esc(String s) { 

        return s.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)"); 

    } 

} 