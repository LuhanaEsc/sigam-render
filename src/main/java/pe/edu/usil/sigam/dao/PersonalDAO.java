package pe.edu.usil.sigam.dao;

import pe.edu.usil.sigam.bean.BeanPersonal; 

  

public interface PersonalDAO { 

    boolean verificarPerfilRegistrado(int idUsuario); 

    boolean agregar(BeanPersonal personal); 

} 