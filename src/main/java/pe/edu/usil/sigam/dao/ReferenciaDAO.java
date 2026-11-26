package pe.edu.usil.sigam.dao;

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanEstablecimiento; 

import pe.edu.usil.sigam.bean.BeanReferencia; 

  

public interface ReferenciaDAO { 

    List<BeanEstablecimiento> listarEstablecimientos(); 

    BeanEstablecimiento buscarEstablecimiento(int idEstablecimiento); 

    int agregar(BeanReferencia referencia); 

    boolean actualizarDocumento(int idReferencia, String rutaPdf); 

} 