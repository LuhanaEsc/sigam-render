package pe.edu.usil.sigam.dao;

import java.time.LocalDate; 

public interface ReporteDAO { 

    int contarCitas(LocalDate desde, LocalDate hasta); 

    int contarInasistencias(LocalDate desde, LocalDate hasta); 

    int sumarCuposProgramados(LocalDate desde, LocalDate hasta); 

    int contarCuposUsados(LocalDate desde, LocalDate hasta); 

    int contarReferencias(LocalDate desde, LocalDate hasta); 

} 