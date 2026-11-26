package pe.edu.usil.sigam.dao;

import java.util.List; 

import pe.edu.usil.sigam.bean.BeanRol; 

  

public interface RolDAO { 

    List<BeanRol> listar(); 

    BeanRol buscar(int idRol); 

} 