package edu.uclm.esi.circuits.services;

public class ProxyBEUusuarios {
    private static ProxyBEUusuarios yo;
    private String urlUsuarios = "http://localhost:8080/usuarios";
    // Constructor privado
    private ProxyBEUusuarios() {
    }
    public static ProxyBEUusuarios get() {
        if(yo == null) {
            yo = new ProxyBEUusuarios();
        }
        return yo;
    }

}
