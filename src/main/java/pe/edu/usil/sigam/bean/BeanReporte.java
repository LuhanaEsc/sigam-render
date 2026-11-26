package pe.edu.usil.sigam.bean;

import java.io.Serializable; 

import java.time.*; 

  

public class BeanReporte implements Serializable { 

    private static final long serialVersionUID = 1L; 

    private LocalDate fechaDesde; 

    private LocalDate fechaHasta; 

    private LocalDateTime fechaGeneracion; 

    private int totalCitas; 

    private int totalInasistencias; 

    private int cuposProgramados; 

    private int cuposUsados; 

    private int totalReferencias; 

  

    public BeanReporte() { } 

  

    public LocalDate getFechaDesde() { return fechaDesde; } 

    public void setFechaDesde(LocalDate fechaDesde) { this.fechaDesde = fechaDesde; } 

  

    public LocalDate getFechaHasta() { return fechaHasta; }
    public void setFechaHasta(LocalDate fechaHasta) { this.fechaHasta = fechaHasta; }

    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDateTime fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }

    public int getTotalCitas() { return totalCitas; }
    public void setTotalCitas(int totalCitas) { this.totalCitas = totalCitas; }

    public int getTotalInasistencias() { return totalInasistencias; }
    public void setTotalInasistencias(int totalInasistencias) { this.totalInasistencias = totalInasistencias; }

    public int getCuposProgramados() { return cuposProgramados; }
    public void setCuposProgramados(int cuposProgramados) { this.cuposProgramados = cuposProgramados; }

    public int getCuposUsados() { return cuposUsados; }
    public void setCuposUsados(int cuposUsados) { this.cuposUsados = cuposUsados; }

    public int getTotalReferencias() { return totalReferencias; }
    public void setTotalReferencias(int totalReferencias) { this.totalReferencias = totalReferencias; }

} 