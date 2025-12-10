package edu.uclm.esi.circuits.model;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity //Indica que la clase es una entidad y se debe mapear a una tabla
public class Circuit {
    //Atributos de la clase Circuit
    @Id @Column(length = 36) //Indica que el atributo es una clave primaria y que el tamaño máximo de la columna es 36  
    private String id;
    @Transient
    private int outputQubits;
    @Transient
    private int[][] table;
    @Column(length = 50) //Indica que el tamaño máximo de la columna es 50
    private String name;
    @Column(length = 100000)
    private String code;
    
    public Circuit() {
        this.id = UUID.randomUUID().toString(); //Devuelve una cadena de 36 caracteres como máximo
    }//Fin de Circuit

    public String getId() {
        return id;
    }//Fin de getId

    public void setId(String id) {
        this.id = id;
    }//Fin de setId


    public void setOutputQubits(int outputQubits) {
        this.outputQubits = outputQubits;
    }//Fin de setoutputQubits

    public void setTable(int[][] table) {
        this.table = table;
    }//Fin de setTable

    public int getOutputQubits() {
        return outputQubits;
    }//Fin de getOutputQubits

    public int[][] getTable() {
        return table;
    }//Fin de getTable

    public String generateCode(String template) {
        StringBuilder initQubits = new StringBuilder();
        StringBuilder gates = new StringBuilder();
        StringBuilder measurements = new StringBuilder();
    
        int numInputs = table[0].length - outputQubits;
        int numOutputs = outputQubits;
    
        for (int i = numInputs; i < numInputs + numOutputs; i++) {
            initQubits.append("circuit.initialize([1, 0], ").append(i).append(")\n");
            measurements.append("circuit.measure(").append(i).append(", ").append(i - numInputs).append(")\n");
        }
    
        for (int i = 0; i < table.length; i++) {
            StringBuilder xGates = new StringBuilder();
            StringBuilder controls = new StringBuilder();
            StringBuilder mcxGates = new StringBuilder();
    
            for (int j = 0; j < numInputs; j++) {
                if (table[i][j] == 0) xGates.append("circuit.x(").append(j).append(")\n");
                if (table[i][j] == 1) controls.append(j).append(", ");
            }
    
            if (controls.length() > 0) controls.setLength(controls.length() - 2);
    
            for (int j = numInputs; j < numInputs + numOutputs; j++) {
                if (table[i][j] == 1) {
                    if (controls.length() > 0)
                        mcxGates.append("circuit.mcx([").append(controls).append("], ").append(j).append(")\n");
                    else
                        mcxGates.append("circuit.x(").append(j).append(")\n");
                }
            }
    
            gates.append(xGates).append(mcxGates).append(xGates).append("circuit.barrier()\n\n");
        }
    
        return template
                .replace("{TOTAL_QUBITS}", String.valueOf(numInputs + numOutputs))
                .replace("{OUTPUT_QUBITS}", String.valueOf(numOutputs))
                .replace("{INIT_QUBITS}", initQubits.toString())
                .replace("{GATES}", gates.toString())
                .replace("{MEASUREMENTS}", measurements.toString());
    }
    
    public void setName(String name) {    
        this.name = name;
    }//Fin de setName
    
    public String getName() {
        return name;
    }//Fin de getName

    public int getQubits() {
        return this.table.length;
    }
    public String getCode() {
        return code;
    }//Fin de getCode

    public void setCode(String code) {
        this.code = code;
    }//Fin de setCode


}//Fin de Circuit
