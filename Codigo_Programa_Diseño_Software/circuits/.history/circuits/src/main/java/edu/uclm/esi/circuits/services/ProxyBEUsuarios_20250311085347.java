package edu.uclm.esi.circuits.services;

import org.apache.hc.client5.http.classic.HttpClient;

import

public class ProxyBEUsuarios {
    private static ProxyBEUsuarios yo;
    private String urlUsuarios = "http://localhost:8081/";

    // Constructor privado
    private ProxyBEUsuarios() {
    }

    public void checkCredit(String token) {
        HttpClient client = new HttpClient();
        String token = client.sendGet("http://localhost:8000/ausers/getBearerToken", null);
        sendSetCredit(jsoCredit, token);
        
    }
    public static ProxyBEUsuarios get() {
        if(yo == null) {
            yo = new ProxyBEUsuarios();
        }
        return yo;
    }

}
