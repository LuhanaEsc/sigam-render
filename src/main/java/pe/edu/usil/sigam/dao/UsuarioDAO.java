package pe.edu.usil.sigam.dao;

import pe.edu.usil.sigam.bean.BeanUsuario; 
  

public interface UsuarioDAO { 

    BeanUsuario buscarPorCodigo(String codigoUsuario); 

    boolean verificarCodigoUnico(String codigoUsuario); 

    int agregar(BeanUsuario usuario); 

    int registrarSesion(int idUsuario, String jti, String ipOrigen, int minutosExpiracion); 

} 