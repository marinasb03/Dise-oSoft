package edu.uclm.esi.circuits.services;

public class ProxyBEUusuarios {
    private static ProxyBEUusuarios yo;
    private string urlUsuarios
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
