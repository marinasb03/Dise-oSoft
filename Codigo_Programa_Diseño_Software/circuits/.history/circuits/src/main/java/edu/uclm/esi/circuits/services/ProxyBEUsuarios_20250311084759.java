package edu.uclm.esi.circuits.services;

public class ProxyBEUsuarios {
    private static ProxyBEUsuarios yo;
    private String urlUsuarios = "http://localhost:8081/";

    // Constructor privado
    private ProxyBEUsuarios() {
    }

    public void checkCredit(String token) {
        
    }
    public static ProxyBEUsuarios get() {
        if(yo == null) {
            yo = new ProxyBEUsuarios();
        }
        return yo;
    }

}
