package edu.uclm.esi.circuits.services;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import edu.uclm.esi.circuits.dao.CircuitDao;
import edu.uclm.esi.circuits.model.Circuit;

@Service
public class CircuitService {

    @Autowired
    private CircuitDao circuitDao;

    public String createCircuit(Map<String, Object> body) {
        return "Hola";

        }
        
    public Map<String, Object> generateCode(Circuit circuit, String token) throws Exception {
        if (circuit.getQubits() > 6){
            if (token == null) {
                throw new Exception("Tienes que estar autenticado para generar un circuito con más de 6 qubits");
            }
            ProxyBEUsuarios.get().checkCredit(token);
        }
        String templateCode = this.readFile("ibm.local.txt"); 
        String code = circuit.generateCode(templateCode);

        //String code = circuit.generateCode();
        if (circuit.getName() != null) { // Si el circuito tiene nombre, lo guardamos
            circuitDao.save(circuit);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("code", code);
        return result;
        }
        
    private String readFile(String fileName) throws IOException {
        ClassLoader classLoader = getClass().getClassLoader();
        try (InputStream is = classLoader.getResourceAsStream(fileName)) {
            if (is == null) {
                throw new FileNotFoundException("Archivo no encontrado: " + fileName);
            }
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private JSONObject readConf(String fileName) throws Exception {
        ClassLoader classLoader = getClass().getClassLoader();
        try (InputStream fis = classLoader.getResourceAsStream(fileName)){
            byte[] data = new byte[fis.available()];
            fis.read(data);
            String conf = new String(data);
            return new JSONObject(conf);
        }
    }

    public Map<String, Object> saveCode(@RequestBody Map<String, Object> body) throws Exception {
        if (body.containsValue("code") ) {
            throw new Exception("The request must contain a name");        
        }
        String token = (String) body.get("token");
        System.out.println(token);
        ProxyBEUsuarios.get().checkCredit(token);
        String name = (String) body.get("name");
        String code = (String) body.get("code");
        Circuit circuit = new Circuit();
        circuit.setName(name);
        circuit.setCode(code);
        circuitDao.save(circuit);
        return body;

    }
    public Map<String, Object> recoverCode(@RequestBody Map<String, Object> body) throws Exception {
        if (body.containsValue("name") ) {
            throw new Exception("The request must contain a name");        
        }
        String name = (String) body.get("name");
        Circuit circuit = circuitDao.findByName(name);
        Map<String, Object> result = new HashMap<>();
        result.put("code", circuit.getCode());
        return result;
    }
}

