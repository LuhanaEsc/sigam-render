package pe.edu.usil.sigam.service;
import java.math.BigDecimal; 
import java.math.RoundingMode; 
import java.util.ArrayList; 
import java.util.List; 
import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 
import pe.edu.usil.sigam.bean.BeanTriaje; 
import pe.edu.usil.sigam.factoria.DAOFactory; 
import pe.edu.usil.sigam.util.NegocioException; 

/** SS03 – Atención Previa: CUS07 Registrar triaje. */ 
public class TriajeService { 
    private final DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.POSTGRESQL); 

    public List<BeanOrdenAtencion> listarCola() { 
        return fabrica.getTriajeDAO().listarCola(); 
    } 

    public BigDecimal calcularIMC(BigDecimal peso, BigDecimal talla) { 
        return peso.divide(talla.multiply(talla), 1, RoundingMode.HALF_UP); 
    } 

    /** ESC07-02: devuelve los campos fuera de rango para marcarlos en rojo. */ 
    public List<String> validarRangos(BeanTriaje t) { 
        List<String> fuera = new ArrayList<>(); 
        if (t.getTemperatura().compareTo(new BigDecimal("34")) < 0 
                || t.getTemperatura().compareTo(new BigDecimal("42")) > 0) fuera.add("temperatura"); 
        if (t.getFrecuenciaCardiaca() < 40 || t.getFrecuenciaCardiaca() > 180) fuera.add("frecuenciaCardiaca"); 
        if (t.getPeso().compareTo(new BigDecimal("2")) < 0 
                || t.getPeso().compareTo(new BigDecimal("300")) > 0) fuera.add("peso"); 
        if (t.getTalla().compareTo(new BigDecimal("0.4")) < 0 
                || t.getTalla().compareTo(new BigDecimal("2.5")) > 0) fuera.add("talla"); 
        if (t.getPresionArterial() == null || !t.getPresionArterial().matches("\\d{2,3}/\\d{2,3}")) 
            fuera.add("presionArterial"); 
        return fuera; 
    } 

    public String proponerPrioridad(BeanTriaje t) { 
        boolean fiebreAlta = t.getTemperatura().compareTo(new BigDecimal("39")) >= 0; 
        boolean taquicardia = t.getFrecuenciaCardiaca() > 120; 
        if (fiebreAlta && taquicardia) return "I"; 
        if (fiebreAlta || taquicardia) return "II"; 
        return "III"; 
    }

    /** ESC07-01. Con valores fuera de rango solo guarda si el enfermero los confirmó. */ 
    public int registrar(BeanTriaje t, boolean valoresConfirmados) throws NegocioException { 
        List<String> fuera = validarRangos(t); 
        if (!fuera.isEmpty() && !valoresConfirmados) 
            throw new NegocioException("Valores fuera de rango: " + String.join(", ", fuera) + ". Corríjalos o confírmelos."); 
        if (t.getPrioridad() == null) t.setPrioridad(proponerPrioridad(t)); 
        return fabrica.getTriajeDAO().agregar(t); 
    } 
} 