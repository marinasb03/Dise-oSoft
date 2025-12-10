package edu.uclm.esi.circuits.services;

import java.io.IOException;

import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.EntityUtils;

public class ProxyBEUsuarios {
    private static ProxyBEUsuarios yo;
    private String urlUsuarios = "http://localhost:8081/tokens/";

    // Constructor privado
    private ProxyBEUsuarios() {
    }

    public void checkCredit(String token) throws Exception {
        String resultContent = null;
        HttpGet httpGet = new HttpGet(this.urlUsuarios + "checkToken?token=" + token);
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            try (CloseableHttpResponse response = httpclient.execute(httpGet)) {
                int code = response.getCode();
                if (code != 200) {
                    throw new Exception("El Servicio  solicitado  requiere pago");
                }
            }
        }  
    }


    public static ProxyBEUsuarios get() {
        if(yo == null) {
            yo = new ProxyBEUsuarios();
        }
        return yo;
    }

}
