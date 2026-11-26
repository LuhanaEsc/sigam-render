package pe.edu.usil.sigam.util;

import java.nio.charset.StandardCharsets; 

import java.security.MessageDigest; 

import java.security.NoSuchAlgorithmException; 

import java.security.SecureRandom; 

import java.util.Base64; 

  

/** Cifra las claves con SHA-256 y sal aleatoria. Formato guardado: sal$hash */ 

public final class HashUtil { 

    private HashUtil() { } 

  

    public static String cifrar(String clave) { 

        byte[] sal = new byte[16]; 

        new SecureRandom().nextBytes(sal); 

        String salB64 = Base64.getEncoder().encodeToString(sal); 

        return salB64 + "$" + hash(salB64, clave); 

    } 

  

    public static boolean verificar(String clave, String guardada) { 

        String[] partes = guardada.split("\\$"); 

        return partes.length == 2 && MessageDigest.isEqual( 

            hash(partes[0], clave).getBytes(StandardCharsets.UTF_8), 

            partes[1].getBytes(StandardCharsets.UTF_8)); 

    } 

  

    private static String hash(String sal, String clave) { 

        try { 

            MessageDigest md = MessageDigest.getInstance("SHA-256"); 

            byte[] r = md.digest((sal + clave).getBytes(StandardCharsets.UTF_8)); 

            return Base64.getEncoder().encodeToString(r); 

        } catch (NoSuchAlgorithmException e) { 

            throw new IllegalStateException(e); 

        } 

    } 

} 