package edu.uclm.esi.circuits.services;

public class ProxyBEUusuarios {
    private static ProxyBEUusuarios yo;
    private String urlUsuarios = "http://localhost:8081/";

    // Constructor privado
    private ProxyBEUusuarios() {
    }

    public void checkCredit(String token) {
        // Llamada a la API de usuarios
    }
    public static ProxyBEUusuarios get() {
        if(yo == null) {
            yo = new ProxyBEUusuarios();
        }
        return yo;
    }

}
