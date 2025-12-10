import { Component } from '@angular/core';
import { Matrix } from './Matrix';
import { CircuitService } from '../circuit.service';

@Component({
  selector: 'app-circuit',
  standalone: false,
  templateUrl: './circuit.component.html',
  styleUrl: './circuit.component.css'
})
export class CircuitComponent {
  inputQubits : number //Con interrogación para que sea opcional (puede no tener valor)
  outputQubits : number
  matrix? : Matrix

  constructor(private service: CircuitService) { 
    this.inputQubits = 3
    this.outputQubits = 3
  }

  buildMatrix(){
    this.matrix = new Matrix(this.inputQubits, this.outputQubits)
  }
  negate(row: number, col: number) {
    if (this.matrix && this.matrix.values[row] !== undefined) {
      this.matrix!.values[row][col] = this.matrix?.values[row][col] == 0 ? 1 : 0;
    }
  }
  generateCode(){
    this.service.generateCode(this.outputQubits,this.matrix).subscribe(
      ok => {console.log("Todo ha ido bien")}
      , error => {console.log("Ha habido un error")}

    )
  }

}
