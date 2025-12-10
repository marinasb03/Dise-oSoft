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
    private int outputQubits;
    @Transient
    private int[][] table;
    @Column(length = 50) //Indica que el tamaño máximo de la columna es 50
    private String name;
    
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

    public String generateCode() {
        StringBuilder code = new StringBuilder();
        code.append("import cirq\n\n");
    
        // Definir los qubits
        code.append("qubits = [cirq.LineQubit(i) for i in range(").append(this.outputQubits).append(")]\n");
        code.append("circuit = cirq.Circuit()\n\n");
    
        // Generar las puertas cuánticas basadas en la tabla
        if (this.table != null) {
            for (int i = 0; i < this.table.length; i++) {
                for (int j = 0; j < this.table[i].length; j++) {
                    if (this.table[i][j] == 1) {
                        code.append("circuit.append(cirq.X(qubits[").append(j).append("]))\n");
                    } else if (this.table[i][j] == 2) {
                        code.append("circuit.append(cirq.H(qubits[").append(j).append("]))\n");
                    }
                }
            }
        }
    
        code.append("\nprint('Circuito generado:')\n");
        code.append("print(circuit)\n");
    
        return code.toString();
    }
    

    public void setName(String name) {
        this.name = name;
    }//Fin de setName
    
    public String getName() {
        return name;
    }//Fin de getName


}//Fin de Circuit
