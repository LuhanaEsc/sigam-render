package pe.edu.usil.sigam.dao;

import pe.edu.usil.sigam.bean.BeanOrdenAtencion; 

  

public interface OrdenAtencionDAO { 

    int siguienteTicket(); 

    int agregar(BeanOrdenAtencion orden); 

    boolean actualizarEstado(int idOrdenAtencion, String estado); 

} 