package edu.uclm.esi.circuits.http;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import edu.uclm.esi.circuits.model.Circuit;
import edu.uclm.esi.circuits.services.CircuitService;
import edu.uclm.esi.circuits.services.ProxyBEUsuarios;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("circuits")
@CrossOrigin("*")
public class CircuitController {

    @Autowired
    private CircuitService service;

    @PostMapping("/createCircuit")
    public String createCircuit(@RequestBody Map<String, Object> body) {
        if (!body.containsKey("table")  || !body.containsKey("outputQubits")) {
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "The request must contain qubits and outputQubits");        
        }//Fin de if
    return this.service.createCircuit(body);
    }// Fin de createCircuit
    
    @PostMapping("/GenerateCode")
    public Map<String, Object> generateCode(HttpServletRequest request, @RequestParam(required = false) String name, @RequestBody Circuit circuit) {
        if (name != null) {
            circuit.setName(name);       
        }//Fin de if
        String token = request.getHeader("token_generacion");
        try {
            return this.service.generateCode(circuit, token);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED, e.getMessage());
        }
    }// Fin de generateCode

    @PostMapping("/SaveCode")
    public Map<String, Object> saveCode(@RequestBody Map<String, Object> body) throws Exception {
        if (!body.containsKey("code")) {
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "The request must contain a code");
        }
        return this.service.saveCode(body);
    }
    @PostMapping("/RecoverCode")
    public Map<String, Object> recoverCode(@RequestBody Map<String, Object> body) throws Exception {
        if (!body.containsKey("name")) {
            throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "The request must contain a code");
        }

        // Aquí puedes continuar con la lógica de recuperar el código
        return this.service.recoverCode(body);
    }



}
