import { Component } from '@angular/core';

@Component({
  selector: 'app-circuit',
  standalone: false,
  templateUrl: './circuit.component.html',
  styleUrl: './circuit.component.css'
})
export class CircuitComponent {
  inputQubits? : number //Con interrogación para que sea opcional (puede no tener valor)
  outputQubits? : number

  constructor() { 
    this.inputQubits = 3
    this.outputQubits = 3
  }

  buildMatrix(){
    console.log("Building matrix")
    console.log("Input qubits: " + this.inputQubits)
    console.log("Output qubits: " + this.outputQubits)
    alert("this.inputQubits: " + this.inputQubits + " this.outputQubits: " + this.outputQubits)
  }

}
